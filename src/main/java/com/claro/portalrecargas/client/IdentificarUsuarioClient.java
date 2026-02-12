package com.claro.portalrecargas.client;

import com.claro.portalrecargas.config.BackendConfig;
import com.claro.portalrecargas.dto.backend.IdentificarUsuarioBackendRequest;
import com.claro.portalrecargas.dto.backend.IdentificarUsuarioBackendResponse;
import com.claro.portalrecargas.exception.Backend4xxException;
import com.claro.portalrecargas.exception.Backend5xxException;
import com.claro.portalrecargas.exception.BackendTimeoutException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.Instant;
import java.util.UUID;

/**
 * Cliente para el servicio backend IdentificarUsuario.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class IdentificarUsuarioClient {

    private static final String SERVICE_NAME = "IdentificarUsuario";

    private final RestClient restClient;
    private final BackendConfig backendConfig;

    /**
     * Llama al servicio backend IdentificarUsuario.
     */
    public IdentificarUsuarioBackendResponse identificarUsuario(IdentificarUsuarioBackendRequest request) {
        String transactionId = getOrGenerateTransactionId();
        String endpoint = backendConfig.getEndpoints().getIdentificarUsuario();
        String fullUrl = backendConfig.getFullUrl(endpoint);

        log.info("[{}] Llamando a backend: {} - {}", transactionId, SERVICE_NAME, fullUrl);

        try {
            // Capturar response como String primero para logging y debugging
            String responseBody = restClient.post()
                    .uri(endpoint)
                    .header("Authorization", backendConfig.getCredentials().getAuthorization())
                    .header("idTransaccion", transactionId)
                    .header("userId", "usrPortComInt")
                    .header("timestamp", Instant.now().toString())
                    .body(request)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, resp) -> {
                        log.error("[{}] Error 4xx del backend {}: status={}", transactionId, SERVICE_NAME,
                                resp.getStatusCode());
                        throw new Backend4xxException(
                                "Error del cliente al llamar al servicio " + SERVICE_NAME,
                                resp.getStatusCode().value(),
                                SERVICE_NAME);
                    })
                    .onStatus(HttpStatusCode::is5xxServerError, (req, resp) -> {
                        log.error("[{}] Error 5xx del backend {}: status={}", transactionId, SERVICE_NAME,
                                resp.getStatusCode());
                        throw new Backend5xxException(
                                "Error del servidor backend " + SERVICE_NAME,
                                resp.getStatusCode().value(),
                                SERVICE_NAME);
                    })
                    .body(String.class); // ← Cambio clave: obtener como String primero

            log.debug("[{}] Response Body recibido: {}", transactionId, responseBody);

            // Deserializar manualmente con ObjectMapper configurado
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

            IdentificarUsuarioBackendResponse response = objectMapper.readValue(
                    responseBody,
                    IdentificarUsuarioBackendResponse.class);

            log.info("[{}] Respuesta exitosa de backend {} - Deserialization OK", transactionId, SERVICE_NAME);
            return response;

        } catch (JsonProcessingException e) {
            log.error("[{}] Error al deserializar JSON del backend {}", transactionId, SERVICE_NAME, e);
            throw new Backend5xxException(
                    "Error al procesar respuesta JSON del servicio " + SERVICE_NAME + ": " + e.getMessage(),
                    500,
                    SERVICE_NAME);
        } catch (Exception ex) {
            if (ex instanceof Backend4xxException || ex instanceof Backend5xxException) {
                throw ex;
            }
            log.error("[{}] Timeout o error de conexión con backend {}", transactionId, SERVICE_NAME, ex);
            throw new BackendTimeoutException(SERVICE_NAME, ex);
        }
    }

    private String getOrGenerateTransactionId() {
        String txId = MDC.get("transactionId");
        return txId != null ? txId : UUID.randomUUID().toString();
    }
}

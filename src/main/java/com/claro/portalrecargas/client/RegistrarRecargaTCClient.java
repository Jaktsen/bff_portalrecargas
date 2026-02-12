package com.claro.portalrecargas.client;

import com.claro.portalrecargas.config.BackendConfig;
import com.claro.portalrecargas.dto.backend.RegistrarRecargaTCBackendRequest;
import com.claro.portalrecargas.dto.backend.RegistrarRecargaTCBackendResponse;
import com.claro.portalrecargas.exception.BackendServiceException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * Cliente para iniciar el registro de una recarga con tarjeta de crédito
 * (RegistrarRecargaTC/v1).
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RegistrarRecargaTCClient {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final BackendConfig backendConfig;

    public RegistrarRecargaTCBackendResponse registrarRecarga(RegistrarRecargaTCBackendRequest request) {
        String endpoint = backendConfig.getEndpoints().getRegistrarRecargaTc();
        log.info("Llamando al servicio backend RegistrarRecargaTC en: {}", endpoint);
        try {
            String responseBody = restClient.post()
                    .uri(endpoint)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (req, res) -> {
                        log.error("Error en el servicio RegistrarRecargaTC: {}", res.getStatusCode());
                        throw new BackendServiceException("Error en servicio backend", res.getStatusCode().value(),
                                "RegistrarRecargaTC");
                    })
                    .body(String.class);

            return objectMapper.readValue(responseBody, RegistrarRecargaTCBackendResponse.class);
        } catch (BackendServiceException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al llamar al servicio RegistrarRecargaTC", e);
            throw new BackendServiceException("Error inesperado", 500, "RegistrarRecargaTC");
        }
    }
}

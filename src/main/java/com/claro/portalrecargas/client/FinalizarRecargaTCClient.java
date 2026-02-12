package com.claro.portalrecargas.client;

import com.claro.portalrecargas.config.BackendConfig;
import com.claro.portalrecargas.dto.backend.FinalizarRecargaTCBackendRequest;
import com.claro.portalrecargas.dto.backend.FinalizarRecargaTCBackendResponse;
import com.claro.portalrecargas.exception.BackendServiceException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * Cliente para finalizar una recarga con tarjeta de crédito
 * (FinalizarRecargaTC/v1).
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FinalizarRecargaTCClient {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final BackendConfig backendConfig;

    public FinalizarRecargaTCBackendResponse finalizarRecarga(FinalizarRecargaTCBackendRequest request) {
        String endpoint = backendConfig.getEndpoints().getFinalizarRecargaTc();
        log.info("Llamando al servicio backend FinalizarRecargaTC en: {}", endpoint);
        try {
            String responseBody = restClient.post()
                    .uri(endpoint)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (req, res) -> {
                        log.error("Error en el servicio FinalizarRecargaTC: {}", res.getStatusCode());
                        throw new BackendServiceException("Error en servicio backend", res.getStatusCode().value(),
                                "FinalizarRecargaTC");
                    })
                    .body(String.class);

            return objectMapper.readValue(responseBody, FinalizarRecargaTCBackendResponse.class);
        } catch (BackendServiceException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al llamar al servicio FinalizarRecargaTC", e);
            throw new BackendServiceException("Error inesperado", 500, "FinalizarRecargaTC");
        }
    }
}

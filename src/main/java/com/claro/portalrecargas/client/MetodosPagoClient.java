package com.claro.portalrecargas.client;

import com.claro.portalrecargas.config.BackendConfig;
import com.claro.portalrecargas.dto.backend.MetodosPagoBackendRequest;
import com.claro.portalrecargas.dto.backend.MetodosPagoBackendResponse;
import com.claro.portalrecargas.exception.BackendServiceException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * Cliente para el servicio backend de Métodos de Pago (MetodosPago/v1).
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MetodosPagoClient {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final BackendConfig backendConfig;

    public MetodosPagoBackendResponse obtenerMetodosPago(MetodosPagoBackendRequest request) {
        String endpoint = backendConfig.getEndpoints().getObtenerMetodosPago();
        log.info("Llamando al servicio backend de Métodos de Pago en: {}", endpoint);
        try {
            String responseBody = restClient.post()
                    .uri(endpoint)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (req, res) -> {
                        log.error("Error en el servicio de Métodos de Pago: {}", res.getStatusCode());
                        throw new BackendServiceException("Error en servicio backend", res.getStatusCode().value(),
                                "MetodosPago");
                    })
                    .body(String.class);

            log.debug("Respuesta del backend MetodosPago: {}", responseBody);
            return objectMapper.readValue(responseBody, MetodosPagoBackendResponse.class);
        } catch (BackendServiceException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al llamar al servicio de Métodos de Pago", e);
            throw new BackendServiceException("Error inesperado", 500, "MetodosPago");
        }
    }
}

package com.claro.portalrecargas.client;

import com.claro.portalrecargas.config.BackendConfig;
import com.claro.portalrecargas.dto.backend.PagarProductoBackendRequest;
import com.claro.portalrecargas.dto.backend.PagarProductoBackendResponse;
import com.claro.portalrecargas.exception.BackendServiceException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * Cliente para el servicio backend de Pago de Recargas/Productos
 * (PagarCompra/v1).
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PagarProductoClient {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final BackendConfig backendConfig;

    public PagarProductoBackendResponse pagarProducto(PagarProductoBackendRequest request) {
        String endpoint = backendConfig.getEndpoints().getPagarProductoCompra();
        log.info("Llamando al servicio backend de Pago de Producto en: {}", endpoint);
        try {
            String responseBody = restClient.post()
                    .uri(endpoint)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), (req, res) -> {
                        log.error("Error en el servicio de Pago de Producto: {}", res.getStatusCode());
                        throw new BackendServiceException("Error en servicio backend", res.getStatusCode().value(),
                                "PagarCompra");
                    })
                    .body(String.class);

            log.debug("Respuesta del backend PagarCompra: {}", responseBody);
            return objectMapper.readValue(responseBody, PagarProductoBackendResponse.class);
        } catch (BackendServiceException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al llamar al servicio de Pago de Producto", e);
            throw new BackendServiceException("Error inesperado", 500, "PagarCompra");
        }
    }
}

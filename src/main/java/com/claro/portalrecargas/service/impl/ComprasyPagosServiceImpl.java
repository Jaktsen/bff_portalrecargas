package com.claro.portalrecargas.service.impl;

import com.claro.portalrecargas.client.IdentificarUsuarioClient;
import com.claro.portalrecargas.dto.backend.IdentificarUsuarioBackendRequest;
import com.claro.portalrecargas.dto.backend.IdentificarUsuarioBackendResponse;
import com.claro.portalrecargas.dto.request.ObtenerTipoClienteRequest;
import com.claro.portalrecargas.dto.response.ObtenerTipoClienteResponse;
import com.claro.portalrecargas.mapper.ComprasyPagosMapper;
import com.claro.portalrecargas.service.ComprasyPagosService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Implementación del servicio de Compras y Pagos.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ComprasyPagosServiceImpl implements ComprasyPagosService {

    private final IdentificarUsuarioClient identificarUsuarioClient;
    private final ComprasyPagosMapper mapper;

    @Override
    public ObtenerTipoClienteResponse obtenerTipoCliente(ObtenerTipoClienteRequest request) {
        log.info("Procesando obtenerTipoCliente para línea: {}", request.getNumLinea());

        // Mapear request frontend a backend
        IdentificarUsuarioBackendRequest backendRequest = mapper.toBackendRequest(request);

        // Llamar al backend
        IdentificarUsuarioBackendResponse backendResponse = identificarUsuarioClient.identificarUsuario(backendRequest);

        // Mapear response backend a frontend
        ObtenerTipoClienteResponse response = mapper.toFrontendResponse(backendResponse);

        String tipoCliente = (response.getMessageResponse() != null
                && response.getMessageResponse().getBody() != null
                && response.getMessageResponse().getBody().getResponseObtenerTipoCliente() != null)
                        ? response.getMessageResponse().getBody().getResponseObtenerTipoCliente().getTipoCliente()
                        : "N/A";
        log.info("Tipo de cliente identificado: {}", tipoCliente);

        return response;
    }
}

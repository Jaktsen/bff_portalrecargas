package com.claro.portalrecargas.service;

import com.claro.portalrecargas.dto.request.ObtenerTipoClienteRequest;
import com.claro.portalrecargas.dto.response.ObtenerTipoClienteResponse;

/**
 * Servicio de negocio para operaciones de Compras y Pagos.
 */
public interface ComprasyPagosService {

    /**
     * Obtiene el tipo de cliente basándose en el número de línea.
     *
     * @param request datos del cliente (numLinea, canal)
     * @return tipo de cliente y datos de la línea
     */
    ObtenerTipoClienteResponse obtenerTipoCliente(ObtenerTipoClienteRequest request);
}

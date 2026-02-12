package com.claro.portalrecargas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Body para la respuesta de registrarRecargaTC (Inicio Transacción).
 * Basado en 'inicioTransaccionTC.json'.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistrarRecargaTCBody {

    private String nombreComercio;
    private String descripcionPago;
    private String codigoMoneda;
    private String montoFacturar;
    private String guardarToken;
    private String numeroOrden;
    private String idComercio;
    private String motorPagosToken;
    private DefaultServiceResponse defaultServiceResponse;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DefaultServiceResponse {
        private String idSesion;
        private String mensaje;
        private String idTransaccional;
        private String idRespuesta;
        private String categoria;
    }
}

package com.claro.portalrecargas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Body para la respuesta de finalizarRecargaTC (Fin Transacción).
 * Basado en 'finTransaccionTC.json'.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FinalizarRecargaTCBody {

    private String type;
    private String fechaCompra;
    private String horaCompra;
    private String importePagado;
    private String simboloMoneda;
    private String valorVenta;
    private String igv;
    private String ruc;
    private String razonSocial;
    private String binTC;
    private String marcaTC;
    private String numeroTC;
    private String emisorTC;
    private String paisTC;
    private String nombreTC;
    private String apellidoTC;
    private String numeroOperacion;
    private String idTransaccionCompra;
    private String codigoAutorizacion;
    private String nroDocumentoAutorizado;
    private String flagActivacion;
    private String emailNotificacion;
    private String tiempoActualizacion;
    private String flagCopiaComprador;
    private String descripcionResultadoOperacion;
    private String codigoResultadoOperacion;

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
    }
}

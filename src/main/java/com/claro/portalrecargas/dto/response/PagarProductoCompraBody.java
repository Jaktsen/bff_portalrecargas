package com.claro.portalrecargas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Body para la respuesta de pagarProductoCompra.
 * Basado en 'pagarProductoCompra.json'.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PagarProductoCompraBody {

    private String type;
    private String fechaCompra;
    private String horaCompra;
    private String fechaVigencia;
    private String horaVigencia;
    private String montoPagado;
    private String simboloMoneda;
    private String puntosPagados;
    private String tiempoActualizacion;
    private String emailNotificacion;
    private String descripcionDeLaCompra;
    private String idTransaccionCompra;
    private String numeroOperacion;
    private String crearInteracion;
    private String modoPago;
    private String estado;

    private Interaction interaccion;
    private DefaultServiceResponse defaultServiceResponse;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DefaultServiceResponse {
        private String idSesion;
        private String mensaje;
        private String mensajeAltaVelocidadError;
        private String idTransaccional;
        private String idRespuesta;
        private String categoria;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Interaction {
        private String vigencia;
        private String monto;
        private String telefono;
        private String nombrePaquete;
        private String vigenciaCcl;
        private String mbIncluido;
        private String zonaRoaming;
        private String telefonoSeguridad;
    }
}

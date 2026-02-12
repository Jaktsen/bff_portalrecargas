package com.claro.portalrecargas.dto.backend;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response DTO del servicio backend de Pago de Producto (PagarCompra/v1).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PagarProductoBackendResponse {

    private MessageResponse messageResponse;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MessageResponse {
        private Header header;
        private Body body;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Header {
        private HeaderResponse headerResponse;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class HeaderResponse {
        private Consumer consumer;
        private Status status;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Consumer {
        private String country;
        private String language;
        private String modulo;
        private String msgid;
        private String operation;
        private String system;
        private String timestamp;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Status {
        private String code;
        private String message;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Body {
        private String horaCompra;
        private String puntosPagados;
        private String simboloMoneda;
        private String type;
        private String fechaCompra;
        private String tiempoActualizacion;
        private DefaultServiceResponse defaultServiceResponse;
        private String emailNotificacion;
        private String descripcionDeLaCompra;
        private String idTransaccionCompra;
        private String numeroOperacion;
        private String montoPagado;
        private String fechaVigencia;
        private String crearInteracion;
        private String modoPago;
        private InteractionBackend interaccion;
        private String horaVigencia;
        private String estado;
    }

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
    public static class InteractionBackend {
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

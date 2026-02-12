package com.claro.portalrecargas.dto.backend;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response DTO del servicio backend de Finalización de Recarga TC
 * (FinalizarRecargaTC/v1).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FinalizarRecargaTCBackendResponse {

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
        private String paisTC;
        private String horaCompra;
        private String flagCopiaComprador;
        private String valorVenta;
        private String nombreTC;
        private String binTC;
        private String razonSocial;
        private String simboloMoneda;
        private String importePagado;
        private String type;
        private String marcaTC;
        private String tiempoActualizacion;
        private DefaultServiceResponse defaultServiceResponse;
        private String emailNotificacion;
        private String apellidoTC;
        private String numeroTC;
        private String idTransaccionCompra;
        private String numeroOperacion;
        private String igv;
        private String nroDocumentoAutorizado;
        private String ruc;
        private String codigoAutorizacion;
        private String flagActivacion;
        private String descripcionResultadoOperacion;
        private String codigoResultadoOperacion;
        private String emisorTC;
        private String fechaCompra;
    }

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

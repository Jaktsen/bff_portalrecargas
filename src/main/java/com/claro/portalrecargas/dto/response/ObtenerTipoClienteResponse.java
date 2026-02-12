package com.claro.portalrecargas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response DTO para la operación obtenerTipoCliente.
 * Sigue la estructura MessageResponse legacy del sistema WEF.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ObtenerTipoClienteResponse {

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
        private ResponseObtenerTipoCliente responseObtenerTipoCliente;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ResponseObtenerTipoCliente {
        private String tipoCliente;
        private String nombreTipoCliente;
        private DatosLinea datosDeLinea;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DatosLinea {
        private String numLinea;
        private String tipoLinea;
        private String plan;
        private String codCliente;
        private String origen;
        private String contractNumber;
        private String custCode;
        private String idProductoServicio;
    }
}

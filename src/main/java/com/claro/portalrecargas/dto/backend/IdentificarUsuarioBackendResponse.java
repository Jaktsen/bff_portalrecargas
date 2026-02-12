package com.claro.portalrecargas.dto.backend;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response DTO del servicio backend IdentificarUsuario.
 * Basado en el contrato SOAP/REST legacy del OSB.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IdentificarUsuarioBackendResponse {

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
        private ResponseIdentificarUsuario responseIdentificarUsuario;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ResponseIdentificarUsuario {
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

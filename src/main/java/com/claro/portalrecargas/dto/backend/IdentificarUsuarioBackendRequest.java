package com.claro.portalrecargas.dto.backend;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO para el servicio backend IdentificarUsuario.
 * Basado en el contrato SOAP/REST legacy del OSB.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IdentificarUsuarioBackendRequest {

    private MessageRequest messageRequest;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MessageRequest {
        private Header header;
        private Body body;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Header {
        private HeaderRequest headerRequest;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class HeaderRequest {
        private Consumer consumer;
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
    public static class Body {
        private RequestIdentificarUsuario requestIdentificarUsuario;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RequestIdentificarUsuario {
        private String numLinea;
        private String canal;
    }
}

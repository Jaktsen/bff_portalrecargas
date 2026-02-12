package com.claro.portalrecargas.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Envoltorio genérico requerido por el frontend Angular.
 * Todas las respuestas del backend deben seguir esta estructura.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComunResponse<T> {

    @JsonProperty("comunResponseType")
    private ComunResponseType<T> comunResponseType;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ComunResponseType<T> {
        @JsonProperty("MessageResponse")
        private MessageResponse<T> messageResponse;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MessageResponse<T> {
        @JsonProperty("Header")
        private Object header; // Puede ser String vacío o HeaderResponse

        @JsonProperty("Body")
        private T body;
    }

    /**
     * Respuesta estándar de servicios que suelen venir dentro del Body.
     */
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

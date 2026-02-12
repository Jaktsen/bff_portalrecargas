package com.claro.portalrecargas.dto.backend;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Response DTO del servicio backend de Métodos de Pago (MetodosPago/v1).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MetodosPagoBackendResponse {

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
        private Boolean flagPaqueteIlimitado;
        private List<MetodoPagoBackend> listaMetodoPago;
        private DefaultServiceResponse defaultServiceResponse;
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
        private String categoria;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MetodoPagoBackend {
        private String idMetodoPago;
        private String nombre;
        private String tipoMetodoPago;
        private String cantidad;
        private String simboloMoneda;
        private String precioMoneda;
        private String estado;
        private String flagMuestraTerminosCondiciones;
        private String fechaCompra;
        private String fechaVigencia;
        private String codValidacionClaroClub;
        private String msgValidacionClaroClub;
        private String totalClaroPuntos;
    }
}

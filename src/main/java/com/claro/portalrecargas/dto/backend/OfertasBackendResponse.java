package com.claro.portalrecargas.dto.backend;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Response DTO del servicio backend de Ofertas (Productos/v1).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OfertasBackendResponse {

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
        private List<ProductoBackend> listaProductosDeCompra;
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
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProductoBackend {
        private String pconId;
        private String pconEstado;
        private String pconFechaInicio;
        private String pconFechaFin;
        private String pconMontoPromocion;
        private String pconPuntosClaro;
        private String pconNombre;
        private String pconDescripcion;
        private String pconVencimiento;
        private String pconMonto;
        private List<CaracteristicaBackend> listaCaracteristicas;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CaracteristicaBackend {
        private String idCaracteristica;
        private String estilo;
        private String orden;
        private String nombre;
    }
}

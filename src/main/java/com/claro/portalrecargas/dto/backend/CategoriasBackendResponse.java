package com.claro.portalrecargas.dto.backend;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Response DTO del servicio backend Categorias.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoriasBackendResponse {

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
        private List<CategoriaBackend> listaCategoriasDeCompra;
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
    public static class CategoriaBackend {
        private String codCategoria;
        private String cacnOrden;
        private String canvCodigoCanal;
        private String catvLogo;
        private String idCategoriaDeCompra;
        private String titulo;
        private String catcEstado;
        private String canvNombre;
        private List<SubCategoriaBackend> listaSubCategorias;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SubCategoriaBackend {
        private String canvCodigoCanal;
        private String titulo;
        private String codCategoria;
        private String precioClaroPuntos;
        private String idCategoriaDeCompra;
        private String catcEstado;
        private String catvLogo;
        private String canvNombre;
        private String cacnOrden;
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

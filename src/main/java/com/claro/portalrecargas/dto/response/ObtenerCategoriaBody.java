package com.claro.portalrecargas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Body para la respuesta de obtenerCategorias.
 * Estructurado según los requerimientos del frontend y el mapeo del backend.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ObtenerCategoriaBody {

    private List<Categoria> listaCategoriasDeCompra;
    private DefaultServiceResponse defaultServiceResponse;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Categoria {
        private String codCategoria;
        private String cacnOrden;
        private String canvCodigoCanal;
        private String catvLogo;
        private String idCategoriaDeCompra;
        private String titulo;
        private String catcEstado;
        private String canvNombre;
        private List<SubCategoria> listaSubCategorias;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SubCategoria {
        private String canvCodigoCanal;
        private String titulo;
        private String codCategoria;
        private String precioClaroPuntos;
        private String idCategoriaDeCompra;
        private String catcEstado;
        private String catvLogo;
        private String canvNombre;
        private String cacnOrden;
        private List<Caracteristica> listaCaracteristicas;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Caracteristica {
        private String idCaracteristica;
        private String estilo;
        private String orden;
        private String nombre;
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
}

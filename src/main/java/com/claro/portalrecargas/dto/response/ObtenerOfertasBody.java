package com.claro.portalrecargas.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Body para la respuesta de obtenerOfertas,
 * siguiendo exactamente el mock 'obtenerOfertaporCategoria.json'.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ObtenerOfertasBody {

    @JsonProperty("listaProductosDeCompra")
    private List<Producto> listaProductosDeCompra;

    @JsonProperty("defaultServiceResponse")
    private DefaultServiceResponse defaultServiceResponse;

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
    public static class Producto {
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
}

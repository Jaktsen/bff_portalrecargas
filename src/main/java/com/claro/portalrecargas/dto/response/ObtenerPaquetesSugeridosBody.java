package com.claro.portalrecargas.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Body para la respuesta de obtenerPaquetesSugeridos.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ObtenerPaquetesSugeridosBody {

    @JsonProperty("paquetes")
    private List<Paquete> paquetes;

    @JsonProperty("mensaje")
    private String mensaje;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Paquete {
        @JsonProperty("id")
        private String id;

        @JsonProperty("nombre")
        private String nombre;

        @JsonProperty("descripcion")
        private String descripcion;

        @JsonProperty("precio")
        private String precio;

        @JsonProperty("duracion")
        private String duracion;

        @JsonProperty("unidad")
        private String unidad;
    }
}
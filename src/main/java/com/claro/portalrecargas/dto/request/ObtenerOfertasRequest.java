package com.claro.portalrecargas.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request para obtener las ofertas de una categoría.
 * Basado en los campos requeridos por el microservicio de Productos.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ObtenerOfertasRequest {

    @NotBlank(message = "El msisdn es obligatorio")
    private String msisdn;

    @NotBlank(message = "El tipo de línea es obligatorio")
    private String tipoLinea;

    @NotBlank(message = "El id de categoría es obligatorio")
    private String idCategoria;

    private String tmCode;
    private String prepagoCode;

    @NotBlank(message = "El canal es obligatorio")
    private String canal;
}

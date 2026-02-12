package com.claro.portalrecargas.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request para obtener los métodos de pago disponibles.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ObtenerMetodosPagoRequest {

    @NotBlank(message = "El msisdn es obligatorio")
    private String msisdn;

    @NotBlank(message = "El tipo de línea es obligatorio")
    private String tipoLinea;

    @NotBlank(message = "El id del producto (pconId) es obligatorio")
    private String pconId;

    private String prepagoCode;
    private String tmCode;

    @NotBlank(message = "El canal es obligatorio")
    private String canal;
}

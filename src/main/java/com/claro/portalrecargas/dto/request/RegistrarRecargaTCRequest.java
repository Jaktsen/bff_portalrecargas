package com.claro.portalrecargas.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request para iniciar el registro de una recarga con tarjeta de crédito.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistrarRecargaTCRequest {

    @NotBlank(message = "El msisdn es obligatorio")
    private String msisdn;

    @NotBlank(message = "El tipo de línea es obligatorio")
    private String tipoLinea;

    @NotBlank(message = "El id del producto (pconId) es obligatorio")
    private String pconId;

    private String tmCode;
    private String prepagoCode;

    @NotBlank(message = "El monto es obligatorio")
    private String monto;

    private String email;

    @NotBlank(message = "El canal es obligatorio")
    private String canal;
}

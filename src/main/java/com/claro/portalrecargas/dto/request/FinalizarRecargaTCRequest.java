package com.claro.portalrecargas.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request para finalizar una recarga con tarjeta de crédito.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FinalizarRecargaTCRequest {

    @NotBlank(message = "El msisdn es obligatorio")
    private String msisdn;

    @NotBlank(message = "El numero de orden es obligatorio")
    private String numeroOrden;

    @NotBlank(message = "El motorPagosToken es obligatorio")
    private String motorPagosToken;
}

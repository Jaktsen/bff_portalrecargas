package com.claro.portalrecargas.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO para la operación pagarProducto.
 * Contiene los datos necesarios para procesar la compra o recarga.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PagarProductoRequest {

    @NotBlank(message = "El msisdn es obligatorio")
    private String msisdn;

    private String tipoLinea;

    @NotBlank(message = "El pconId (ID producto) es obligatorio")
    private String pconId;

    private String tmCode;

    private String prepagoCode;

    @NotBlank(message = "El idMetodoPago es obligatorio")
    private String idMetodoPago;

    private String tipoMetodoPago;

    private String monto;

    private String email;

    @NotBlank(message = "El canal es obligatorio")
    private String canal;
}

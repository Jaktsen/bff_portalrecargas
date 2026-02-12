package com.claro.portalrecargas.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO para la operación obtenerTipoCliente.
 * Identifica el tipo de cliente basándose en el número de línea.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ObtenerTipoClienteRequest {

    @NotBlank(message = "El número de línea es obligatorio")
    @Pattern(regexp = "^51[0-9]{9}$", message = "El número de línea debe comenzar con 51 y tener 11 dígitos")
    private String numLinea;

    @NotBlank(message = "El canal es obligatorio")
    @Pattern(regexp = "^[1-9]$", message = "El canal debe ser un dígito entre 1 y 9")
    private String canal;
}

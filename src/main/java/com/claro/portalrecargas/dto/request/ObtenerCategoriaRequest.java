package com.claro.portalrecargas.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request para obtener categorias de productos")
public class ObtenerCategoriaRequest {

    @NotBlank(message = "El numero de linea es obligatorio")
    @Schema(description = "Número de línea del cliente", example = "51987654321")
    private String numLinea;

    @NotBlank(message = "El canal es obligatorio")
    @Schema(description = "Canal de venta", example = "3")
    private String canal;

    @Schema(description = "Tipo de línea (PREPAGO, POSTPAGO, etc.)", example = "PREPAGO")
    private String tipoLinea;

    @Schema(description = "Código de plan tarifario", example = "BPR")
    private String tmCode;

    @Schema(description = "Código de plan comercial prepago", example = "123")
    private String prepagoCode;
}

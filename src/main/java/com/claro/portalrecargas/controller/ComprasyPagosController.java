package com.claro.portalrecargas.controller;

import com.claro.portalrecargas.dto.request.ObtenerTipoClienteRequest;
import com.claro.portalrecargas.dto.response.ObtenerTipoClienteResponse;
import com.claro.portalrecargas.service.ComprasyPagosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller REST para operaciones de Compras y Pagos.
 * Expone endpoints del BFF que reemplazan el portlet WEF legacy.
 */
@Slf4j
@RestController
@RequestMapping("/v1/comprasy-pagos")
@RequiredArgsConstructor
@Tag(name = "Compras y Pagos", description = "Operaciones para compras, recargas y pagos")
public class ComprasyPagosController {

    private final ComprasyPagosService comprasyPagosService;

    @Operation(summary = "Obtener tipo de cliente", description = "Identifica el tipo de cliente (PREPAGO, POSTPAGO, etc.) basándose en el número de línea")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tipo de cliente identificado exitosamente", content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, schema = @Schema(implementation = ObtenerTipoClienteResponse.class))),
            @ApiResponse(responseCode = "400", description = "Request inválido"),
            @ApiResponse(responseCode = "502", description = "Error en servicio backend"),
            @ApiResponse(responseCode = "504", description = "Timeout del backend")
    })
    @PostMapping(value = "/obtener-tipo-cliente", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ObtenerTipoClienteResponse> obtenerTipoCliente(
            @Valid @RequestBody ObtenerTipoClienteRequest request) {

        log.info("POST /v1/comprasy-pagos/obtener-tipo-cliente - numLinea: {}, canal: {}",
                request.getNumLinea(), request.getCanal());

        ObtenerTipoClienteResponse response = comprasyPagosService.obtenerTipoCliente(request);

        return ResponseEntity.ok(response);
    }
}

package com.claro.portalrecargas.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Body para la respuesta de obtenerSaldo.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ObtenerSaldoBody {

    @JsonProperty("saldoPrincipal")
    private String saldoPrincipal;

    @JsonProperty("saldoExtra")
    private String saldoExtra;

    @JsonProperty("saldoTotal")
    private String saldoTotal;

    @JsonProperty("datosDisponibles")
    private String datosDisponibles;

    @JsonProperty("minutosDisponibles")
    private String minutosDisponibles;

    @JsonProperty("mensajesDisponibles")
    private String mensajesDisponibles;

    @JsonProperty("moneda")
    private String moneda;

    @JsonProperty("fechaExpiracion")
    private String fechaExpiracion;
}
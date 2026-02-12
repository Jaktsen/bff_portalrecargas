package com.claro.portalrecargas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * Body para la respuesta de obtenerMetodosdePago.
 * Basado en 'obtenerMetodosPago.json'.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ObtenerMetodosPagoBody {

    private Boolean flagPaqueteIlimitado;
    private List<MetodoPago> listaMetodoPago;
    private DefaultServiceResponse defaultServiceResponse;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DefaultServiceResponse {
        private String idSesion;
        private String mensaje;
        private String idTransaccional;
        private String idRespuesta;
        private String categoria;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MetodoPago {
        private String idMetodoPago;
        private String nombre;
        private String tipoMetodoPago;
        private String cantidad;
        private String simboloMoneda;
        private String precioMoneda;
        private String estado;
        private String flagMuestraTerminosCondiciones;
        private String fechaCompra;
        private String fechaVigencia;
        private String codValidacionClaroClub;
        private String msgValidacionClaroClub;
        private String totalClaroPuntos;
    }
}

package com.claro.portalrecargas.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Body para la respuesta de obtenerTipoCliente,
 * siguiendo exactamente el mock 'obtenerTipoCliente.json'.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ObtenerTipoClienteBody {

    @JsonProperty("defaultServiceResponse")
    private DefaultServiceResponse defaultServiceResponse;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DefaultServiceResponse {
        private String planRoaming;
        private String codigoBloqueo;
        private String codigoPlanTarifario;
        private String mensaje;
        private String msisdn;
        private String tipoCliente;
        private String idRespuesta;
        private String tipoLinea;
        private String codigoPlanComercial;
        private String emailClaro;
        private String csIdPub;
        private String pivot;
    }
}

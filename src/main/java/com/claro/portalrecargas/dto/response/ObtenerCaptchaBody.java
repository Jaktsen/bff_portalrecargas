package com.claro.portalrecargas.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Body para la respuesta de obtenerCaptcha.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ObtenerCaptchaBody {

    @JsonProperty("captchaId")
    private String captchaId;

    @JsonProperty("captchaImage")
    private String captchaImage;

    @JsonProperty("expiracion")
    private Integer expiracion;
}
package com.claro.portalrecargas.config;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;

/**
 * Configuración de backend externalizada desde JNDI legacy.
 * Mapea variables com.claro.endpoint.* a propiedades Spring Boot.
 */
@Data
@Validated
@Configuration
@ConfigurationProperties(prefix = "claro.backend")
public class BackendConfig {

    @NotBlank
    private String baseUrl;

    private Endpoints endpoints = new Endpoints();
    private Credentials credentials = new Credentials();
    private Timeout timeout = new Timeout();

    @Data
    public static class Endpoints {
        @NotBlank
        private String identificarUsuario;
        private String obtenerDatosLinea;
        @NotBlank
        private String obtenerCategorias;
        @NotBlank
        private String obtenerOfertas;
        @NotBlank
        private String obtenerMetodosPago;
        @NotBlank
        private String pagarProductoCompra;
        private String validarProductoCompra;
        private String enviarToken;
        private String validarToken;
        private String validarLdap;
        private String enviarNotificaciones;
        private String obtenerUltimaRecarga;
        private String roaming;
        private String obtenerCreditoSaldo;
        private String confirmarAdelanto;
        private String favoritos;
        private String registrarRecargaTc;
        private String finalizarRecargaTc;
        private String obtenerCategoriasXProducto;
        private String validarDegradacion;
        private String obtenerSaldo;
    }

    @Data
    public static class Credentials {
        @NotBlank
        private String authorization;
        private String authorizationPortal;
        private String authorizationPortalRecarga;
    }

    @Data
    public static class Timeout {
        private Duration connect = Duration.ofSeconds(5);
        private Duration read = Duration.ofSeconds(30);
    }

    /**
     * Construye URL completa concatenando baseUrl + endpoint
     */
    public String getFullUrl(String endpoint) {
        return baseUrl + endpoint;
    }

    /**
     * Selecciona credencial apropiada según la operación
     */
    public String getCredentialForOperation(String operation) {
        if (operation != null) {
            if (operation.toLowerCase().contains("recarga")) {
                return credentials.getAuthorizationPortalRecarga();
            } else if (operation.toLowerCase().contains("portal")) {
                return credentials.getAuthorizationPortal();
            }
        }
        return credentials.getAuthorization();
    }
}

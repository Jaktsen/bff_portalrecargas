package com.claro.portalrecargas.config;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.*;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuración de Swagger/OpenAPI para documentación de la API.
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("BFF Portal Recargas API")
                        .version("1.0.0")
                        .description("""
                                Backend for Frontend (BFF) para el Portal de Recargas Claro Perú.

                                Este BFF moderniza los servicios legacy del WebSphere Portal/WEF, ofreciendo:
                                - APIs RESTful modernas siguiendo estándares OpenAPI
                                - Manejo estandarizado de errores
                                - Logging estructurado con trazabilidad de transacciones
                                - Abstracción de backends legacy

                                **Versión Actual**: POC - Operación `obtenerTipoCliente` implementada
                                """)
                        .contact(new Contact()
                                .name("Equipo de Desarrollo BFF")
                                .email("equipo-bff@claro.com.pe")))
                .servers(List.of(
                        new Server().url("http://localhost:8080/api").description("Servidor Local (Docker)"),
                        new Server().url("https://dev-bffportalrecargas.claro.com.pe/api")
                                .description("Servidor de Desarrollo"),
                        new Server().url("https://qa-bffportalrecargas.claro.com.pe/api").description("Servidor de QA"),
                        new Server().url("https://bffportalrecargas.claro.com.pe/api")
                                .description("Servidor de Producción")));
    }
}

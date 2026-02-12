package com.claro.portalrecargas.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

/**
 * Configuración de clientes HTTP para comunicación con backend.
 */
@Configuration
@RequiredArgsConstructor
public class RestClientConfig {

    private final BackendConfig backendConfig;

    @Bean
    public RestClient restClient(RestClient.Builder builder) {
        return builder
                .baseUrl(backendConfig.getBaseUrl())
                .defaultHeader("Content-Type", "application/json")
                .defaultHeader("Accept", "application/json")
                .build();
    }
}

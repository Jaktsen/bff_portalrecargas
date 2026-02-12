package com.claro.portalrecargas.client;

import com.claro.portalrecargas.config.BackendConfig;
import com.claro.portalrecargas.dto.backend.IdentificarUsuarioBackendRequest;
import com.claro.portalrecargas.dto.backend.IdentificarUsuarioBackendResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.client.RestClient;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de integración para IdentificarUsuarioClient.
 */
@SpringBootTest
@ActiveProfiles("local")
class IdentificarUsuarioClientIntegrationTest {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private BackendConfig backendConfig;

    @Test
    void testJSONParsing() throws Exception {
        // Simular el JSON que devuelve WireMock
        String mockResponse = """
                {
                  "messageResponse": {
                    "header": {
                      "headerResponse": {
                        "consumer": {
                          "country": "PE",
                          "language": "EN",
                          "modulo": "identificausuario",
                          "msgid": "test-123",
                          "operation": "obtenerTipoCliente",
                          "system": "APPMICLARO",
                          "timestamp": "2026-02-10T10:30:00-05:00"
                        },
                        "status": {
                          "code": "0",
                          "message": "OK"
                        }
                      }
                    },
                    "body": {
                      "responseIdentificarUsuario": {
                        "tipoCliente": "1",
                        "nombreTipoCliente": "PREPAGO"
                      }
                    }
                  }
                }
                """;

        // Intentar parsear
        IdentificarUsuarioBackendResponse response = objectMapper.readValue(mockResponse,
                IdentificarUsuarioBackendResponse.class);

        assertNotNull(response);
        assertNotNull(response.getMessageResponse());
        assertEquals("1", response.getMessageResponse().getBody().getResponseIdentificarUsuario().getTipoCliente());

        System.out.println("✅ JSON parsing successful!");
        System.out.println("Response: " + objectMapper.writeValueAsString(response));
    }

    @Test
    void testRealWiremockCall() {
        // Crear RestClient para WireMock
        RestClient restClient = RestClient.builder()
                .baseUrl(backendConfig.getBaseUrl())
                .defaultHeader("Content-Type", MediaType.APPLICATION_JSON_VALUE)
                .build();

        // Construir request mínimo
        IdentificarUsuarioBackendRequest request = new IdentificarUsuarioBackendRequest();
        IdentificarUsuarioBackendRequest.MessageRequest messageRequest = IdentificarUsuarioBackendRequest.MessageRequest
                .builder()
                .header(IdentificarUsuarioBackendRequest.Header.builder().build())
                .body(IdentificarUsuarioBackendRequest.Body.builder().build())
                .build();
        request.setMessageRequest(messageRequest);

        // Llamar a WireMock
        IdentificarUsuarioBackendResponse response = restClient.post()
                .uri("/services/IdentificarUsuario/v1")
                .body(request)
                .retrieve()
                .body(IdentificarUsuarioBackendResponse.class);

        assertNotNull(response);
        System.out.println("✅ WireMock call successful!");
    }
}

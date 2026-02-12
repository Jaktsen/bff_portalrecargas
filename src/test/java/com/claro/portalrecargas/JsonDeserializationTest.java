package com.claro.portalrecargas;

import com.claro.portalrecargas.dto.backend.IdentificarUsuarioBackendResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class JsonDeserializationTest {

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testDeserializeWiremockResponse() throws Exception {
        // JSON exacto que devuelve WireMock
        String json = """
                {
                  "messageResponse": {
                    "header": {
                      "headerResponse": {
                        "consumer": {
                          "country": "PE",
                          "language": "EN",
                          "modulo": "identificausuario",
                          "msgid": "mock-123",
                          "operation": "obtenerTipoCliente",
                          "system": "APPMICLARO",
                          "timestamp": "2026-02-10T10:30:00-05:00"
                        },
                        "status": {
                          "code": "0",
                          "message": "Operación exitosa"
                        }
                      }
                    },
                    "body": {
                      "responseIdentificarUsuario": {
                        "tipoCliente": "1",
                        "nombreTipoCliente": "PREPAGO",
                        "datosDeLinea": {
                          "numLinea": "51987654321",
                          "tipoLinea": "1",
                          "plan": "Claro Prepago 10",
                          "codCliente": "CLI123456",
                          "origen": "MICLARO",
                          "contractNumber": "CON789012",
                          "custCode": "CUST345",
                          "idProductoServicio": "PROD678"
                        }
                      }
                    }
                  }
                }
                """;

        // Intentar deserializar
        IdentificarUsuarioBackendResponse response = objectMapper.readValue(json,
                IdentificarUsuarioBackendResponse.class);

        // Verificaciones
        assertNotNull(response);
        assertNotNull(response.getMessageResponse());
        assertEquals("1", response.getMessageResponse().getBody().getResponseIdentificarUsuario().getTipoCliente());
        assertEquals("PREPAGO",
                response.getMessageResponse().getBody().getResponseIdentificarUsuario().getNombreTipoCliente());

        System.out.println("✅ Deserialización exitosa!");
        System.out.println("Tipo Cliente: "
                + response.getMessageResponse().getBody().getResponseIdentificarUsuario().getTipoCliente());
    }
}

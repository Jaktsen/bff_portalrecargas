package com.claro.portalrecargas.controller;

import com.claro.portalrecargas.dto.request.ObtenerTipoClienteRequest;
import com.claro.portalrecargas.dto.response.ComunResponse;
import com.claro.portalrecargas.dto.response.ObtenerTipoClienteBody;
import com.claro.portalrecargas.service.ComprasyPagosService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ComprasyPagosController.class)
class ComprasyPagosControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private ObjectMapper objectMapper;

        @MockBean
        private ComprasyPagosService comprasyPagosService;

        @Test
        void obtenerTipoCliente_ValidRequest_ReturnsOk() throws Exception {
                // Given
                ObtenerTipoClienteRequest request = ObtenerTipoClienteRequest.builder()
                                .numLinea("51987654321")
                                .canal("3")
                                .build();

                ComunResponse<ObtenerTipoClienteBody> response = ComunResponse.<ObtenerTipoClienteBody>builder()
                                .build();
                when(comprasyPagosService.obtenerTipoCliente(any())).thenReturn(response);

                // When & Then
                mockMvc.perform(post("/api/v1/comprasy-pagos/obtener-tipo-cliente")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isOk())
                                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
        }

        @Test
        void obtenerTipoCliente_InvalidNumLinea_ReturnsBadRequest() throws Exception {
                // Given - número de línea inválido
                ObtenerTipoClienteRequest request = ObtenerTipoClienteRequest.builder()
                                .numLinea("123456") // Inválido
                                .canal("3")
                                .build();

                // When & Then
                mockMvc.perform(post("/api/v1/comprasy-pagos/obtener-tipo-cliente")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isBadRequest());
        }

        @Test
        void obtenerTipoCliente_MissingCanal_ReturnsBadRequest() throws Exception {
                // Given - canal faltante
                ObtenerTipoClienteRequest request = ObtenerTipoClienteRequest.builder()
                                .numLinea("51987654321")
                                .build();

                // When & Then
                mockMvc.perform(post("/api/v1/comprasy-pagos/obtener-tipo-cliente")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))
                                .andExpect(status().isBadRequest());
        }
}

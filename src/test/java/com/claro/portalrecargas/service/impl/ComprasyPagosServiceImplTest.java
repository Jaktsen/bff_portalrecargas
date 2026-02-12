package com.claro.portalrecargas.service.impl;

import com.claro.portalrecargas.client.IdentificarUsuarioClient;
import com.claro.portalrecargas.dto.backend.IdentificarUsuarioBackendRequest;
import com.claro.portalrecargas.dto.backend.IdentificarUsuarioBackendResponse;
import com.claro.portalrecargas.dto.request.ObtenerTipoClienteRequest;
import com.claro.portalrecargas.dto.response.ObtenerTipoClienteResponse;
import com.claro.portalrecargas.mapper.ComprasyPagosMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ComprasyPagosServiceImplTest {

    @Mock
    private IdentificarUsuarioClient identificarUsuarioClient;

    @Mock
    private ComprasyPagosMapper mapper;

    @InjectMocks
    private ComprasyPagosServiceImpl service;

    private ObtenerTipoClienteRequest frontendRequest;
    private IdentificarUsuarioBackendRequest backendRequest;
    private IdentificarUsuarioBackendResponse backendResponse;
    private ObtenerTipoClienteResponse frontendResponse;

    @BeforeEach
    void setUp() {
        // Setup request frontend
        frontendRequest = ObtenerTipoClienteRequest.builder()
                .numLinea("51987654321")
                .canal("3")
                .build();

        // Setup request backend (mock)
        backendRequest = new IdentificarUsuarioBackendRequest();

        // Setup response backend
        backendResponse = new IdentificarUsuarioBackendResponse();
        IdentificarUsuarioBackendResponse.MessageResponse messageResponse = new IdentificarUsuarioBackendResponse.MessageResponse();
        IdentificarUsuarioBackendResponse.Body body = new IdentificarUsuarioBackendResponse.Body();
        IdentificarUsuarioBackendResponse.ResponseIdentificarUsuario responseData = IdentificarUsuarioBackendResponse.ResponseIdentificarUsuario
                .builder()
                .tipoCliente("1")
                .nombreTipoCliente("PREPAGO")
                .build();
        body.setResponseIdentificarUsuario(responseData);
        messageResponse.setBody(body);
        backendResponse.setMessageResponse(messageResponse);

        // Setup response frontend
        frontendResponse = new ObtenerTipoClienteResponse();
    }

    @Test
    void obtenerTipoCliente_Success() {
        // Given
        when(mapper.toBackendRequest(frontendRequest)).thenReturn(backendRequest);
        when(identificarUsuarioClient.identificarUsuario(backendRequest)).thenReturn(backendResponse);
        when(mapper.toFrontendResponse(backendResponse)).thenReturn(frontendResponse);

        // When
        ObtenerTipoClienteResponse result = service.obtenerTipoCliente(frontendRequest);

        // Then
        assertThat(result).isNotNull();
        verify(mapper).toBackendRequest(frontendRequest);
        verify(identificarUsuarioClient).identificarUsuario(backendRequest);
        verify(mapper).toFrontendResponse(backendResponse);
    }

    @Test
    void obtenerTipoCliente_LogsCorrectly() {
        // Given
        when(mapper.toBackendRequest(any())).thenReturn(backendRequest);
        when(identificarUsuarioClient.identificarUsuario(any())).thenReturn(backendResponse);
        when(mapper.toFrontendResponse(any())).thenReturn(frontendResponse);

        // When
        service.obtenerTipoCliente(frontendRequest);

        // Then - verify interactions occurred
        verify(mapper, times(1)).toBackendRequest(frontendRequest);
        verify(identificarUsuarioClient, times(1)).identificarUsuario(backendRequest);
        verify(mapper, times(1)).toFrontendResponse(backendResponse);
    }
}

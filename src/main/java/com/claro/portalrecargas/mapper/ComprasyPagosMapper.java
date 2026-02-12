package com.claro.portalrecargas.mapper;

import com.claro.portalrecargas.dto.backend.IdentificarUsuarioBackendRequest;
import com.claro.portalrecargas.dto.backend.IdentificarUsuarioBackendResponse;
import com.claro.portalrecargas.dto.request.ObtenerTipoClienteRequest;
import com.claro.portalrecargas.dto.response.ObtenerTipoClienteResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Mapper MapStruct para conversiones entre DTOs frontend y backend.
 */
@Mapper(componentModel = "spring")
public interface ComprasyPagosMapper {

        DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssXXX")
                        .withZone(ZoneId.of("America/Lima"));

        /**
         * Mapea del request frontend al request backend.
         */
        @Mapping(target = "messageRequest", expression = "java(buildBackendRequest(request))")
        IdentificarUsuarioBackendRequest toBackendRequest(ObtenerTipoClienteRequest request);

        /**
         * Mapea del response backend al response frontend.
         * El backend usa 'responseIdentificarUsuario' pero el frontend espera
         * 'responseObtenerTipoCliente'.
         */
        @Mapping(target = "messageResponse.header", source = "messageResponse.header")
        @Mapping(target = "messageResponse.body.responseObtenerTipoCliente.tipoCliente", source = "messageResponse.body.responseIdentificarUsuario.tipoCliente")
        @Mapping(target = "messageResponse.body.responseObtenerTipoCliente.nombreTipoCliente", source = "messageResponse.body.responseIdentificarUsuario.nombreTipoCliente")
        @Mapping(target = "messageResponse.body.responseObtenerTipoCliente.datosDeLinea", source = "messageResponse.body.responseIdentificarUsuario.datosDeLinea")
        ObtenerTipoClienteResponse toFrontendResponse(IdentificarUsuarioBackendResponse backendResponse);

        /**
         * Construye el request completo del backend con headers.
         */
        default IdentificarUsuarioBackendRequest.MessageRequest buildBackendRequest(ObtenerTipoClienteRequest request) {
                return IdentificarUsuarioBackendRequest.MessageRequest.builder()
                                .header(buildHeader())
                                .body(buildBody(request))
                                .build();
        }

        default IdentificarUsuarioBackendRequest.Header buildHeader() {
                return IdentificarUsuarioBackendRequest.Header.builder()
                                .headerRequest(IdentificarUsuarioBackendRequest.HeaderRequest.builder()
                                                .consumer(IdentificarUsuarioBackendRequest.Consumer.builder()
                                                                .country("PE")
                                                                .language("EN")
                                                                .modulo("identificausuario")
                                                                .msgid(UUID.randomUUID().toString())
                                                                .operation("obtenerTipoCliente")
                                                                .system("APPMICLARO")
                                                                .timestamp(FORMATTER.format(Instant.now()))
                                                                .build())
                                                .build())
                                .build();
        }

        default IdentificarUsuarioBackendRequest.Body buildBody(ObtenerTipoClienteRequest request) {
                return IdentificarUsuarioBackendRequest.Body.builder()
                                .requestIdentificarUsuario(
                                                IdentificarUsuarioBackendRequest.RequestIdentificarUsuario.builder()
                                                                .numLinea(request.getNumLinea())
                                                                .canal(request.getCanal())
                                                                .build())
                                .build();
        }
}

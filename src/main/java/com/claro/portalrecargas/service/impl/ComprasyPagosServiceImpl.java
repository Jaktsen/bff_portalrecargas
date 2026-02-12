package com.claro.portalrecargas.service.impl;

import com.claro.portalrecargas.client.IdentificarUsuarioClient;
import com.claro.portalrecargas.client.CategoriasClient;
import com.claro.portalrecargas.client.OfertasClient;
import com.claro.portalrecargas.client.MetodosPagoClient;
import com.claro.portalrecargas.client.PagarProductoClient;
import com.claro.portalrecargas.client.RegistrarRecargaTCClient;
import com.claro.portalrecargas.client.FinalizarRecargaTCClient;
import com.claro.portalrecargas.dto.backend.*;
import com.claro.portalrecargas.dto.request.*;
import com.claro.portalrecargas.dto.response.*;
import com.claro.portalrecargas.mapper.ComprasyPagosMapper;
import com.claro.portalrecargas.service.ComprasyPagosService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

// ==================== NUEVOS IMPORTS ====================
import com.claro.portalrecargas.dto.response.ObtenerCaptchaBody;
import com.claro.portalrecargas.dto.response.ObtenerPaquetesSugeridosBody;
import com.claro.portalrecargas.dto.response.ObtenerSaldoBody;

/**
 * Implementación del servicio de Compras y Pagos.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ComprasyPagosServiceImpl implements ComprasyPagosService {

    private final IdentificarUsuarioClient identificarUsuarioClient;
    private final CategoriasClient categoriasClient;
    private final OfertasClient ofertasClient;
    private final MetodosPagoClient metodosPagoClient;
    private final PagarProductoClient pagarProductoClient;
    private final RegistrarRecargaTCClient registrarRecargaTCClient;
    private final FinalizarRecargaTCClient finalizarRecargaTCClient;
    private final ComprasyPagosMapper mapper;

    @Override
    public ComunResponse<ObtenerTipoClienteBody> obtenerTipoCliente(ObtenerTipoClienteRequest request) {
        log.info("Procesando obtenerTipoCliente para línea: {}", request.getNumLinea());
        IdentificarUsuarioBackendRequest backendRequest = mapper.toBackendRequest(request);
        IdentificarUsuarioBackendResponse backendResponse = identificarUsuarioClient.identificarUsuario(backendRequest);
        return mapper.toFrontendResponse(backendResponse);
    }

    @Override
    public ComunResponse<ObtenerCategoriaBody> obtenerCategoria(ObtenerCategoriaRequest request) {
        log.info("Procesando obtenerCategoria para canal: {}", request.getCanal());
        CategoriasBackendRequest backendRequest = mapper.toBackendRequest(request);
        CategoriasBackendResponse backendResponse = categoriasClient.obtenerCategorias(backendRequest);
        return mapper.toFrontendResponse(backendResponse);
    }

    @Override
    public ComunResponse<ObtenerOfertasBody> obtenerOfertas(ObtenerOfertasRequest request) {
        log.info("Procesando obtenerOfertas para msisdn: {} y categoría: {}", request.getMsisdn(),
                request.getIdCategoria());
        OfertasBackendRequest backendRequest = mapper.toBackendRequest(request);
        OfertasBackendResponse backendResponse = ofertasClient.obtenerOfertas(backendRequest);
        return mapper.toFrontendResponse(backendResponse);
    }

    @Override
    public ComunResponse<ObtenerMetodosPagoBody> obtenerMetodosdePago(ObtenerMetodosPagoRequest request) {
        log.info("Procesando obtenerMetodosdePago para msisdn: {} y producto: {}", request.getMsisdn(),
                request.getPconId());
        MetodosPagoBackendRequest backendRequest = mapper.toBackendRequest(request);
        MetodosPagoBackendResponse backendResponse = metodosPagoClient.obtenerMetodosPago(backendRequest);
        return mapper.toFrontendResponse(backendResponse);
    }

    @Override
    public ComunResponse<PagarProductoCompraBody> pagarProductoCompra(PagarProductoRequest request) {
        log.info("Procesando pagarProductoCompra para msisdn: {} y producto: {}", request.getMsisdn(),
                request.getPconId());
        PagarProductoBackendRequest backendRequest = mapper.toBackendRequest(request);
        PagarProductoBackendResponse backendResponse = pagarProductoClient.pagarProducto(backendRequest);
        return mapper.toFrontendResponse(backendResponse);
    }

    @Override
    public ComunResponse<RegistrarRecargaTCBody> registrarRecargaTC(RegistrarRecargaTCRequest request) {
        log.info("Procesando registrarRecargaTC para msisdn: {}", request.getMsisdn());
        RegistrarRecargaTCBackendRequest backendRequest = mapper.toBackendRequest(request);
        RegistrarRecargaTCBackendResponse backendResponse = registrarRecargaTCClient.registrarRecarga(backendRequest);
        return mapper.toFrontendResponse(backendResponse);
    }

    @Override
    public ComunResponse<FinalizarRecargaTCBody> finalizarRecargaTC(FinalizarRecargaTCRequest request) {
        log.info("Procesando finalizarRecargaTC para msisdn: {} y orden: {}", request.getMsisdn(),
                request.getNumeroOrden());
        FinalizarRecargaTCBackendRequest backendRequest = mapper.toBackendRequest(request);
        FinalizarRecargaTCBackendResponse backendResponse = finalizarRecargaTCClient.finalizarRecarga(backendRequest);
        return mapper.toFrontendResponse(backendResponse);
    }

    @Override
    public ComunResponse<ObtenerCaptchaBody> obtenerCaptcha() {
        log.info("Procesando obtenerCaptcha - Retornando mock");

        // TODO: Implementar llamada al backend real cuando esté disponible
        ObtenerCaptchaBody body = ObtenerCaptchaBody.builder()
                .captchaId("CAPTCHA-" + System.currentTimeMillis())
                .captchaImage(
                        "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mNk+M9QDwADhgGAWjR9awAAAABJRU5ErkJggg==")
                .expiracion(300) // 5 minutos
                .build();

        ComunResponse.MessageResponse<ObtenerCaptchaBody> messageResponse = ComunResponse.MessageResponse
                .<ObtenerCaptchaBody>builder()
                .header("")
                .body(body)
                .build();

        ComunResponse.ComunResponseType<ObtenerCaptchaBody> responseType = ComunResponse.ComunResponseType
                .<ObtenerCaptchaBody>builder()
                .messageResponse(messageResponse)
                .build();

        return ComunResponse.<ObtenerCaptchaBody>builder()
                .comunResponseType(responseType)
                .build();
    }

    @Override
    public ComunResponse<ObtenerPaquetesSugeridosBody> obtenerPaquetesSugeridos(String numLinea) {
        log.info("Procesando obtenerPaquetesSugeridos para línea: {} - Retornando mock", numLinea);

        // TODO: Implementar llamada al backend real cuando esté disponible
        ObtenerPaquetesSugeridosBody.Paquete paquete1 = ObtenerPaquetesSugeridosBody.Paquete.builder()
                .id("PKG001")
                .nombre("Paquete 1GB")
                .descripcion("1GB de datos + 100 minutos")
                .precio("10.00")
                .duracion("7")
                .unidad("días")
                .build();

        ObtenerPaquetesSugeridosBody.Paquete paquete2 = ObtenerPaquetesSugeridosBody.Paquete.builder()
                .id("PKG002")
                .nombre("Paquete 3GB")
                .descripcion("3GB de datos + 300 minutos")
                .precio("25.00")
                .duracion("15")
                .unidad("días")
                .build();

        ObtenerPaquetesSugeridosBody body = ObtenerPaquetesSugeridosBody.builder()
                .paquetes(java.util.Arrays.asList(paquete1, paquete2))
                .mensaje("Paquetes sugeridos obtenidos exitosamente")
                .build();

        ComunResponse.MessageResponse<ObtenerPaquetesSugeridosBody> messageResponse = ComunResponse.MessageResponse
                .<ObtenerPaquetesSugeridosBody>builder()
                .header("")
                .body(body)
                .build();

        ComunResponse.ComunResponseType<ObtenerPaquetesSugeridosBody> responseType = ComunResponse.ComunResponseType
                .<ObtenerPaquetesSugeridosBody>builder()
                .messageResponse(messageResponse)
                .build();

        return ComunResponse.<ObtenerPaquetesSugeridosBody>builder()
                .comunResponseType(responseType)
                .build();
    }

    @Override
    public ComunResponse<ObtenerSaldoBody> obtenerSaldo(String numLinea) {
        log.info("Procesando obtenerSaldo para línea: {} - Retornando mock", numLinea);

        // TODO: Implementar llamada al backend real cuando esté disponible
        ObtenerSaldoBody body = ObtenerSaldoBody.builder()
                .saldoPrincipal("25.50")
                .saldoExtra("5.00")
                .saldoTotal("30.50")
                .datosDisponibles("2.5")
                .minutosDisponibles("120")
                .mensajesDisponibles("50")
                .moneda("PEN")
                .fechaExpiracion("2026-03-15")
                .build();

        ComunResponse.MessageResponse<ObtenerSaldoBody> messageResponse = ComunResponse.MessageResponse
                .<ObtenerSaldoBody>builder()
                .header("")
                .body(body)
                .build();

        ComunResponse.ComunResponseType<ObtenerSaldoBody> responseType = ComunResponse.ComunResponseType
                .<ObtenerSaldoBody>builder()
                .messageResponse(messageResponse)
                .build();

        return ComunResponse.<ObtenerSaldoBody>builder()
                .comunResponseType(responseType)
                .build();
    }
}

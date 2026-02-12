package com.claro.portalrecargas.mapper;

import com.claro.portalrecargas.dto.backend.*;
import com.claro.portalrecargas.dto.request.*;
import com.claro.portalrecargas.dto.response.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Mapper MapStruct para conversiones entre DTOs frontend y backend.
 */
@Mapper(componentModel = "spring")
public interface ComprasyPagosMapper {

        DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssXXX")
                        .withZone(ZoneId.of("America/Lima"));

        /**
         * Mapea del request frontend al request backend para IdentificarUsuario.
         */
        @Mapping(target = "messageRequest", expression = "java(buildBackendRequest(request))")
        IdentificarUsuarioBackendRequest toBackendRequest(ObtenerTipoClienteRequest request);

        /**
         * Mapea del request frontend al request backend para Categorias.
         */
        @Mapping(target = "messageRequest", expression = "java(buildCategoriasBackendRequest(request))")
        CategoriasBackendRequest toBackendRequest(ObtenerCategoriaRequest request);

        /**
         * Mapea del request frontend al request backend para Ofertas.
         */
        @Mapping(target = "messageRequest", expression = "java(buildOfertasBackendRequest(request))")
        OfertasBackendRequest toBackendRequest(ObtenerOfertasRequest request);

        /**
         * Mapea del request frontend al request backend para Metodos de Pago.
         */
        @Mapping(target = "messageRequest", expression = "java(buildMetodosPagoBackendRequest(request))")
        MetodosPagoBackendRequest toBackendRequest(ObtenerMetodosPagoRequest request);

        /**
         * Mapea del request frontend al request backend para Pago de Producto.
         */
        @Mapping(target = "messageRequest", expression = "java(buildPagarProductoBackendRequest(request))")
        PagarProductoBackendRequest toBackendRequest(PagarProductoRequest request);

        /**
         * Mapea del request frontend al request backend para Inicio Recarga TC.
         */
        @Mapping(target = "messageRequest", expression = "java(buildRegistrarRecargaTCBackendRequest(request))")
        RegistrarRecargaTCBackendRequest toBackendRequest(RegistrarRecargaTCRequest request);

        /**
         * Mapea del request frontend al request backend para Fin Recarga TC.
         */
        @Mapping(target = "messageRequest", expression = "java(buildFinalizarRecargaTCBackendRequest(request))")
        FinalizarRecargaTCBackendRequest toBackendRequest(FinalizarRecargaTCRequest request);

        /**
         * Mapea del response backend al formato 'comunResponseType' para
         * obtenerTipoCliente.
         */
        default ComunResponse<ObtenerTipoClienteBody> toFrontendResponse(
                        IdentificarUsuarioBackendResponse backendResponse) {
                if (backendResponse == null || backendResponse.getMessageResponse() == null) {
                        return null;
                }

                var backendBody = backendResponse.getMessageResponse().getBody().getResponseIdentificarUsuario();

                ObtenerTipoClienteBody.DefaultServiceResponse defaultResponse = ObtenerTipoClienteBody.DefaultServiceResponse
                                .builder()
                                .tipoCliente(backendBody.getTipoCliente())
                                .tipoLinea(backendBody.getDatosDeLinea() != null
                                                ? backendBody.getDatosDeLinea().getTipoLinea()
                                                : null)
                                .msisdn(backendBody.getDatosDeLinea() != null
                                                ? backendBody.getDatosDeLinea().getNumLinea()
                                                : null)
                                .codigoPlanTarifario(backendBody.getDatosDeLinea() != null
                                                ? backendBody.getDatosDeLinea().getPlan()
                                                : null)
                                .mensaje(backendResponse.getMessageResponse().getHeader().getHeaderResponse()
                                                .getStatus().getMessage())
                                .idRespuesta(backendResponse.getMessageResponse().getHeader().getHeaderResponse()
                                                .getStatus().getCode())
                                .pivot("1")
                                .build();

                return ComunResponse.<ObtenerTipoClienteBody>builder()
                                .comunResponseType(ComunResponse.ComunResponseType.<ObtenerTipoClienteBody>builder()
                                                .messageResponse(ComunResponse.MessageResponse
                                                                .<ObtenerTipoClienteBody>builder()
                                                                .header("")
                                                                .body(ObtenerTipoClienteBody.builder()
                                                                                .defaultServiceResponse(defaultResponse)
                                                                                .build())
                                                                .build())
                                                .build())
                                .build();
        }

        /**
         * Mapea del response backend al formato 'comunResponseType' para
         * obtenerCategoria.
         */
        default ComunResponse<ObtenerCategoriaBody> toFrontendResponse(CategoriasBackendResponse backendResponse) {
                if (backendResponse == null || backendResponse.getMessageResponse() == null) {
                        return null;
                }

                var backendBody = backendResponse.getMessageResponse().getBody();

                ObtenerCategoriaBody body = ObtenerCategoriaBody.builder()
                                .listaCategoriasDeCompra(backendBody.getListaCategoriasDeCompra().stream()
                                                .map(this::mapCategoria)
                                                .collect(Collectors.toList()))
                                .defaultServiceResponse(ObtenerCategoriaBody.DefaultServiceResponse.builder()
                                                .idSesion(backendBody.getDefaultServiceResponse().getIdSesion())
                                                .mensaje(backendBody.getDefaultServiceResponse().getMensaje())
                                                .idTransaccional(backendBody.getDefaultServiceResponse()
                                                                .getIdTransaccional())
                                                .idRespuesta(backendBody.getDefaultServiceResponse().getIdRespuesta())
                                                .build())
                                .build();

                return ComunResponse.<ObtenerCategoriaBody>builder()
                                .comunResponseType(ComunResponse.ComunResponseType.<ObtenerCategoriaBody>builder()
                                                .messageResponse(ComunResponse.MessageResponse
                                                                .<ObtenerCategoriaBody>builder()
                                                                .header("")
                                                                .body(body)
                                                                .build())
                                                .build())
                                .build();
        }

        /**
         * Mapea del response backend al formato 'comunResponseType' para
         * obtenerOfertas.
         */
        default ComunResponse<ObtenerOfertasBody> toFrontendResponse(OfertasBackendResponse backendResponse) {
                if (backendResponse == null || backendResponse.getMessageResponse() == null) {
                        return null;
                }

                var backendBody = backendResponse.getMessageResponse().getBody();

                ObtenerOfertasBody body = ObtenerOfertasBody.builder()
                                .listaProductosDeCompra(
                                                backendBody.getListaProductosDeCompra() != null
                                                                ? backendBody.getListaProductosDeCompra().stream()
                                                                                .map(this::mapProducto)
                                                                                .collect(Collectors.toList())
                                                                : null)
                                .defaultServiceResponse(ObtenerOfertasBody.DefaultServiceResponse.builder()
                                                .idSesion(backendBody.getDefaultServiceResponse().getIdSesion())
                                                .mensaje(backendBody.getDefaultServiceResponse().getMensaje())
                                                .idTransaccional(backendBody.getDefaultServiceResponse()
                                                                .getIdTransaccional())
                                                .idRespuesta(backendBody.getDefaultServiceResponse().getIdRespuesta())
                                                .build())
                                .build();

                return ComunResponse.<ObtenerOfertasBody>builder()
                                .comunResponseType(ComunResponse.ComunResponseType.<ObtenerOfertasBody>builder()
                                                .messageResponse(ComunResponse.MessageResponse
                                                                .<ObtenerOfertasBody>builder()
                                                                .header("")
                                                                .body(body)
                                                                .build())
                                                .build())
                                .build();
        }

        /**
         * Mapea del response backend al formato 'comunResponseType' para
         * obtenerMetodosdePago.
         */
        default ComunResponse<ObtenerMetodosPagoBody> toFrontendResponse(MetodosPagoBackendResponse backendResponse) {
                if (backendResponse == null || backendResponse.getMessageResponse() == null) {
                        return null;
                }

                var backendBody = backendResponse.getMessageResponse().getBody();

                ObtenerMetodosPagoBody body = ObtenerMetodosPagoBody.builder()
                                .flagPaqueteIlimitado(backendBody.getFlagPaqueteIlimitado())
                                .listaMetodoPago(
                                                backendBody.getListaMetodoPago() != null
                                                                ? backendBody.getListaMetodoPago().stream()
                                                                                .map(this::mapMetodoPago)
                                                                                .collect(Collectors.toList())
                                                                : null)
                                .defaultServiceResponse(ObtenerMetodosPagoBody.DefaultServiceResponse.builder()
                                                .idSesion(backendBody.getDefaultServiceResponse().getIdSesion())
                                                .mensaje(backendBody.getDefaultServiceResponse().getMensaje())
                                                .idTransaccional(backendBody.getDefaultServiceResponse()
                                                                .getIdTransaccional())
                                                .idRespuesta(backendBody.getDefaultServiceResponse().getIdRespuesta())
                                                .categoria(backendBody.getDefaultServiceResponse().getCategoria())
                                                .build())
                                .build();

                return ComunResponse.<ObtenerMetodosPagoBody>builder()
                                .comunResponseType(ComunResponse.ComunResponseType.<ObtenerMetodosPagoBody>builder()
                                                .messageResponse(ComunResponse.MessageResponse
                                                                .<ObtenerMetodosPagoBody>builder()
                                                                .header("")
                                                                .body(body)
                                                                .build())
                                                .build())
                                .build();
        }

        /**
         * Mapea del response backend al formato 'comunResponseType' para
         * pagarProductoCompra.
         */
        default ComunResponse<PagarProductoCompraBody> toFrontendResponse(
                        PagarProductoBackendResponse backendResponse) {
                if (backendResponse == null || backendResponse.getMessageResponse() == null) {
                        return null;
                }

                var backendBody = backendResponse.getMessageResponse().getBody();

                PagarProductoCompraBody body = PagarProductoCompraBody.builder()
                                .type(backendBody.getType())
                                .fechaCompra(backendBody.getFechaCompra())
                                .horaCompra(backendBody.getHoraCompra())
                                .fechaVigencia(backendBody.getFechaVigencia())
                                .horaVigencia(backendBody.getHoraVigencia())
                                .montoPagado(backendBody.getMontoPagado())
                                .simboloMoneda(backendBody.getSimboloMoneda())
                                .puntosPagados(backendBody.getPuntosPagados())
                                .tiempoActualizacion(backendBody.getTiempoActualizacion())
                                .emailNotificacion(backendBody.getEmailNotificacion())
                                .descripcionDeLaCompra(backendBody.getDescripcionDeLaCompra())
                                .idTransaccionCompra(backendBody.getIdTransaccionCompra())
                                .numeroOperacion(backendBody.getNumeroOperacion())
                                .crearInteracion(backendBody.getCrearInteracion())
                                .modoPago(backendBody.getModoPago())
                                .estado(backendBody.getEstado())
                                .interaccion(backendBody.getInteraccion() != null
                                                ? mapInteraction(backendBody.getInteraccion())
                                                : null)
                                .defaultServiceResponse(PagarProductoCompraBody.DefaultServiceResponse.builder()
                                                .idSesion(backendBody.getDefaultServiceResponse().getIdSesion())
                                                .mensaje(backendBody.getDefaultServiceResponse().getMensaje())
                                                .mensajeAltaVelocidadError(backendBody.getDefaultServiceResponse()
                                                                .getMensajeAltaVelocidadError())
                                                .idTransaccional(backendBody.getDefaultServiceResponse()
                                                                .getIdTransaccional())
                                                .idRespuesta(backendBody.getDefaultServiceResponse().getIdRespuesta())
                                                .categoria(backendBody.getDefaultServiceResponse().getCategoria())
                                                .build())
                                .build();

                return ComunResponse.<PagarProductoCompraBody>builder()
                                .comunResponseType(ComunResponse.ComunResponseType.<PagarProductoCompraBody>builder()
                                                .messageResponse(ComunResponse.MessageResponse
                                                                .<PagarProductoCompraBody>builder()
                                                                .header("")
                                                                .body(body)
                                                                .build())
                                                .build())
                                .build();
        }

        /**
         * Mapea del response backend al formato 'comunResponseType' para
         * registrarRecargaTC.
         */
        default ComunResponse<RegistrarRecargaTCBody> toFrontendResponse(
                        RegistrarRecargaTCBackendResponse backendResponse) {
                if (backendResponse == null || backendResponse.getMessageResponse() == null) {
                        return null;
                }

                var backendBody = backendResponse.getMessageResponse().getBody();

                RegistrarRecargaTCBody body = RegistrarRecargaTCBody.builder()
                                .nombreComercio(backendBody.getNombreComercio())
                                .descripcionPago(backendBody.getDescripcionPago())
                                .codigoMoneda(backendBody.getCodigoMoneda())
                                .montoFacturar(backendBody.getMontoFacturar())
                                .guardarToken(backendBody.getGuardarToken())
                                .numeroOrden(backendBody.getNumeroOrden())
                                .idComercio(backendBody.getIdComercio())
                                .motorPagosToken(backendBody.getMotorPagosToken())
                                .defaultServiceResponse(RegistrarRecargaTCBody.DefaultServiceResponse.builder()
                                                .idSesion(backendBody.getDefaultServiceResponse().getIdSesion())
                                                .mensaje(backendBody.getDefaultServiceResponse().getMensaje())
                                                .idTransaccional(backendBody.getDefaultServiceResponse()
                                                                .getIdTransaccional())
                                                .idRespuesta(backendBody.getDefaultServiceResponse().getIdRespuesta())
                                                .categoria(backendBody.getDefaultServiceResponse().getCategoria())
                                                .build())
                                .build();

                return ComunResponse.<RegistrarRecargaTCBody>builder()
                                .comunResponseType(ComunResponse.ComunResponseType.<RegistrarRecargaTCBody>builder()
                                                .messageResponse(ComunResponse.MessageResponse
                                                                .<RegistrarRecargaTCBody>builder()
                                                                .header("")
                                                                .body(body)
                                                                .build())
                                                .build())
                                .build();
        }

        /**
         * Mapea del response backend al formato 'comunResponseType' para
         * finalizarRecargaTC.
         */
        default ComunResponse<FinalizarRecargaTCBody> toFrontendResponse(
                        FinalizarRecargaTCBackendResponse backendResponse) {
                if (backendResponse == null || backendResponse.getMessageResponse() == null) {
                        return null;
                }

                var backendBody = backendResponse.getMessageResponse().getBody();

                FinalizarRecargaTCBody body = FinalizarRecargaTCBody.builder()
                                .type(backendBody.getType())
                                .fechaCompra(backendBody.getFechaCompra() != null ? backendBody.getFechaCompra()
                                                : backendBody.getHoraCompra())
                                .horaCompra(backendBody.getHoraCompra())
                                .importePagado(backendBody.getImportePagado())
                                .simboloMoneda(backendBody.getSimboloMoneda())
                                .valorVenta(backendBody.getValorVenta())
                                .igv(backendBody.getIgv())
                                .ruc(backendBody.getRuc())
                                .razonSocial(backendBody.getRazonSocial())
                                .binTC(backendBody.getBinTC())
                                .marcaTC(backendBody.getMarcaTC())
                                .numeroTC(backendBody.getNumeroTC())
                                .emisorTC(backendBody.getEmisorTC())
                                .paisTC(backendBody.getPaisTC())
                                .nombreTC(backendBody.getNombreTC())
                                .apellidoTC(backendBody.getApellidoTC())
                                .numeroOperacion(backendBody.getNumeroOperacion())
                                .idTransaccionCompra(backendBody.getIdTransaccionCompra())
                                .codigoAutorizacion(backendBody.getCodigoAutorizacion())
                                .nroDocumentoAutorizado(backendBody.getNroDocumentoAutorizado())
                                .flagActivacion(backendBody.getFlagActivacion())
                                .emailNotificacion(backendBody.getEmailNotificacion())
                                .tiempoActualizacion(backendBody.getTiempoActualizacion())
                                .flagCopiaComprador(backendBody.getFlagCopiaComprador())
                                .descripcionResultadoOperacion(backendBody.getDescripcionResultadoOperacion())
                                .codigoResultadoOperacion(backendBody.getCodigoResultadoOperacion())
                                .defaultServiceResponse(FinalizarRecargaTCBody.DefaultServiceResponse.builder()
                                                .idSesion(backendBody.getDefaultServiceResponse().getIdSesion())
                                                .mensaje(backendBody.getDefaultServiceResponse().getMensaje())
                                                .idTransaccional(backendBody.getDefaultServiceResponse()
                                                                .getIdTransaccional())
                                                .idRespuesta(backendBody.getDefaultServiceResponse().getIdRespuesta())
                                                .build())
                                .build();

                return ComunResponse.<FinalizarRecargaTCBody>builder()
                                .comunResponseType(ComunResponse.ComunResponseType.<FinalizarRecargaTCBody>builder()
                                                .messageResponse(ComunResponse.MessageResponse
                                                                .<FinalizarRecargaTCBody>builder()
                                                                .header("")
                                                                .body(body)
                                                                .build())
                                                .build())
                                .build();
        }

        default PagarProductoCompraBody.Interaction mapInteraction(
                        PagarProductoBackendResponse.InteractionBackend backend) {
                return PagarProductoCompraBody.Interaction.builder()
                                .vigencia(backend.getVigencia())
                                .monto(backend.getMonto())
                                .telefono(backend.getTelefono())
                                .nombrePaquete(backend.getNombrePaquete())
                                .vigenciaCcl(backend.getVigenciaCcl())
                                .mbIncluido(backend.getMbIncluido())
                                .zonaRoaming(backend.getZonaRoaming())
                                .telefonoSeguridad(backend.getTelefonoSeguridad())
                                .build();
        }

        default ObtenerCategoriaBody.Categoria mapCategoria(CategoriasBackendResponse.CategoriaBackend backend) {
                return ObtenerCategoriaBody.Categoria.builder()
                                .codCategoria(backend.getCodCategoria())
                                .cacnOrden(backend.getCacnOrden())
                                .canvCodigoCanal(backend.getCanvCodigoCanal())
                                .catvLogo(backend.getCatvLogo())
                                .idCategoriaDeCompra(backend.getIdCategoriaDeCompra())
                                .titulo(backend.getTitulo())
                                .catcEstado(backend.getCatcEstado())
                                .canvNombre(backend.getCanvNombre())
                                .listaSubCategorias(
                                                backend.getListaSubCategorias() != null
                                                                ? backend.getListaSubCategorias().stream()
                                                                                .map(this::mapSubCategoria)
                                                                                .collect(Collectors.toList())
                                                                : null)
                                .build();
        }

        default ObtenerCategoriaBody.SubCategoria mapSubCategoria(
                        CategoriasBackendResponse.SubCategoriaBackend backend) {
                return ObtenerCategoriaBody.SubCategoria.builder()
                                .canvCodigoCanal(backend.getCanvCodigoCanal())
                                .titulo(backend.getTitulo())
                                .codCategoria(backend.getCodCategoria())
                                .precioClaroPuntos(backend.getPrecioClaroPuntos())
                                .idCategoriaDeCompra(backend.getIdCategoriaDeCompra())
                                .catcEstado(backend.getCatcEstado())
                                .catvLogo(backend.getCatvLogo())
                                .canvNombre(backend.getCanvNombre())
                                .cacnOrden(backend.getCacnOrden())
                                .listaCaracteristicas(
                                                backend.getListaCaracteristicas() != null
                                                                ? backend.getListaCaracteristicas().stream()
                                                                                .map(this::mapCaracteristica)
                                                                                .collect(Collectors.toList())
                                                                : null)
                                .build();
        }

        default ObtenerCategoriaBody.Caracteristica mapCaracteristica(
                        CategoriasBackendResponse.CaracteristicaBackend backend) {
                return ObtenerCategoriaBody.Caracteristica.builder()
                                .idCaracteristica(backend.getIdCaracteristica())
                                .estilo(backend.getEstilo())
                                .orden(backend.getOrden())
                                .nombre(backend.getNombre())
                                .build();
        }

        default ObtenerOfertasBody.Producto mapProducto(OfertasBackendResponse.ProductoBackend backend) {
                return ObtenerOfertasBody.Producto.builder()
                                .pconId(backend.getPconId())
                                .pconEstado(backend.getPconEstado())
                                .pconFechaInicio(backend.getPconFechaInicio())
                                .pconFechaFin(backend.getPconFechaFin())
                                .pconMontoPromocion(backend.getPconMontoPromocion())
                                .pconPuntosClaro(backend.getPconPuntosClaro())
                                .pconNombre(backend.getPconNombre())
                                .pconDescripcion(backend.getPconDescripcion())
                                .pconVencimiento(backend.getPconVencimiento())
                                .pconMonto(backend.getPconMonto())
                                .listaCaracteristicas(
                                                backend.getListaCaracteristicas() != null
                                                                ? backend.getListaCaracteristicas().stream()
                                                                                .map(this::mapOfertaCaracteristica)
                                                                                .collect(Collectors.toList())
                                                                : null)
                                .build();
        }

        default ObtenerOfertasBody.Caracteristica mapOfertaCaracteristica(
                        OfertasBackendResponse.CaracteristicaBackend backend) {
                return ObtenerOfertasBody.Caracteristica.builder()
                                .idCaracteristica(backend.getIdCaracteristica())
                                .estilo(backend.getEstilo())
                                .orden(backend.getOrden())
                                .nombre(backend.getNombre())
                                .build();
        }

        default ObtenerMetodosPagoBody.MetodoPago mapMetodoPago(MetodosPagoBackendResponse.MetodoPagoBackend backend) {
                return ObtenerMetodosPagoBody.MetodoPago.builder()
                                .idMetodoPago(backend.getIdMetodoPago())
                                .nombre(backend.getNombre())
                                .tipoMetodoPago(backend.getTipoMetodoPago())
                                .cantidad(backend.getCantidad())
                                .simboloMoneda(backend.getSimboloMoneda())
                                .precioMoneda(backend.getPrecioMoneda())
                                .estado(backend.getEstado())
                                .flagMuestraTerminosCondiciones(backend.getFlagMuestraTerminosCondiciones())
                                .fechaCompra(backend.getFechaCompra())
                                .fechaVigencia(backend.getFechaVigencia())
                                .codValidacionClaroClub(backend.getCodValidacionClaroClub())
                                .msgValidacionClaroClub(backend.getMsgValidacionClaroClub())
                                .totalClaroPuntos(backend.getTotalClaroPuntos())
                                .build();
        }

        // Helpers de construcción de requests backend
        default IdentificarUsuarioBackendRequest.MessageRequest buildBackendRequest(ObtenerTipoClienteRequest request) {
                return IdentificarUsuarioBackendRequest.MessageRequest.builder()
                                .header(buildHeader("identificausuario", "obtenerTipoCliente"))
                                .body(IdentificarUsuarioBackendRequest.Body.builder()
                                                .requestIdentificarUsuario(
                                                                IdentificarUsuarioBackendRequest.RequestIdentificarUsuario
                                                                                .builder()
                                                                                .numLinea(request.getNumLinea())
                                                                                .canal(request.getCanal())
                                                                                .build())
                                                .build())
                                .build();
        }

        default CategoriasBackendRequest.MessageRequest buildCategoriasBackendRequest(ObtenerCategoriaRequest request) {
                return CategoriasBackendRequest.MessageRequest.builder()
                                .header(buildCategoriasHeader())
                                .body(CategoriasBackendRequest.Body.builder()
                                                .requestObtenerCategoria(
                                                                CategoriasBackendRequest.RequestObtenerCategoria
                                                                                .builder()
                                                                                .tipoLinea(request.getTipoLinea())
                                                                                .tmCode(request.getTmCode())
                                                                                .prepagoCode(request.getPrepagoCode())
                                                                                .codigoCanal(request.getCanal())
                                                                                .build())
                                                .build())
                                .build();
        }

        default OfertasBackendRequest.MessageRequest buildOfertasBackendRequest(ObtenerOfertasRequest request) {
                return OfertasBackendRequest.MessageRequest.builder()
                                .header(buildOfertasHeader())
                                .body(OfertasBackendRequest.Body.builder()
                                                .requestObtenerOfertas(
                                                                OfertasBackendRequest.RequestObtenerOfertas.builder()
                                                                                .msisdn(request.getMsisdn())
                                                                                .tipoLinea(request.getTipoLinea())
                                                                                .idCategoria(request.getIdCategoria())
                                                                                .tmCode(request.getTmCode())
                                                                                .prepagoCode(request.getPrepagoCode())
                                                                                .codigoCanal(request.getCanal())
                                                                                .build())
                                                .build())
                                .build();
        }

        default MetodosPagoBackendRequest.MessageRequest buildMetodosPagoBackendRequest(
                        ObtenerMetodosPagoRequest request) {
                return MetodosPagoBackendRequest.MessageRequest.builder()
                                .header(buildMetodosPagoHeader())
                                .body(MetodosPagoBackendRequest.Body.builder()
                                                .requestObtenerMetodosPago(
                                                                MetodosPagoBackendRequest.RequestObtenerMetodosPago
                                                                                .builder()
                                                                                .msisdn(request.getMsisdn())
                                                                                .tipoLinea(request.getTipoLinea())
                                                                                .pconId(request.getPconId())
                                                                                .tmCode(request.getTmCode())
                                                                                .prepagoCode(request.getPrepagoCode())
                                                                                .codigoCanal(request.getCanal())
                                                                                .build())
                                                .build())
                                .build();
        }

        default PagarProductoBackendRequest.MessageRequest buildPagarProductoBackendRequest(
                        PagarProductoRequest request) {
                return PagarProductoBackendRequest.MessageRequest.builder()
                                .header(buildPagarProductoHeader())
                                .body(PagarProductoBackendRequest.Body.builder()
                                                .requestPagarProductoDeCompra(
                                                                PagarProductoBackendRequest.RequestPagarProductoDeCompra
                                                                                .builder()
                                                                                .msisdn(request.getMsisdn())
                                                                                .tipoLinea(request.getTipoLinea())
                                                                                .pconId(request.getPconId())
                                                                                .tmCode(request.getTmCode())
                                                                                .prepagoCode(request.getPrepagoCode())
                                                                                .idMetodoPago(request.getIdMetodoPago())
                                                                                .tipoMetodoPago(request
                                                                                                .getTipoMetodoPago())
                                                                                .monto(request.getMonto())
                                                                                .email(request.getEmail())
                                                                                .codigoCanal(request.getCanal())
                                                                                .build())
                                                .build())
                                .build();
        }

        default IdentificarUsuarioBackendRequest.Header buildHeader(String modulo, String operation) {
                return IdentificarUsuarioBackendRequest.Header.builder()
                                .headerRequest(IdentificarUsuarioBackendRequest.HeaderRequest.builder()
                                                .consumer(IdentificarUsuarioBackendRequest.Consumer.builder()
                                                                .country("PE").language("ES").modulo(modulo)
                                                                .msgid(UUID.randomUUID().toString())
                                                                .operation(operation).system("APPMICLARO")
                                                                .timestamp(FORMATTER.format(Instant.now()))
                                                                .build())
                                                .build())
                                .build();
        }

        default CategoriasBackendRequest.Header buildCategoriasHeader() {
                return CategoriasBackendRequest.Header.builder()
                                .headerRequest(CategoriasBackendRequest.HeaderRequest.builder()
                                                .consumer(CategoriasBackendRequest.Consumer.builder()
                                                                .country("PE").language("ES").modulo("categorias")
                                                                .msgid(UUID.randomUUID().toString())
                                                                .operation("obtenerCategoria").system("APPMICLARO")
                                                                .timestamp(FORMATTER.format(Instant.now()))
                                                                .build())
                                                .build())
                                .build();
        }

        default OfertasBackendRequest.Header buildOfertasHeader() {
                return OfertasBackendRequest.Header.builder()
                                .headerRequest(OfertasBackendRequest.HeaderRequest.builder()
                                                .consumer(OfertasBackendRequest.Consumer.builder()
                                                                .country("PE").language("ES").modulo("productos")
                                                                .msgid(UUID.randomUUID().toString())
                                                                .operation("obtenerOfertas").system("APPMICLARO")
                                                                .timestamp(FORMATTER.format(Instant.now()))
                                                                .build())
                                                .build())
                                .build();
        }

        default MetodosPagoBackendRequest.Header buildMetodosPagoHeader() {
                return MetodosPagoBackendRequest.Header.builder()
                                .headerRequest(MetodosPagoBackendRequest.HeaderRequest.builder()
                                                .consumer(MetodosPagoBackendRequest.Consumer.builder()
                                                                .country("PE").language("ES").modulo("metodospago")
                                                                .msgid(UUID.randomUUID().toString())
                                                                .operation("obtenerMetodosPago").system("APPMICLARO")
                                                                .timestamp(FORMATTER.format(Instant.now()))
                                                                .build())
                                                .build())
                                .build();
        }

        default PagarProductoBackendRequest.Header buildPagarProductoHeader() {
                return PagarProductoBackendRequest.Header.builder()
                                .headerRequest(PagarProductoBackendRequest.HeaderRequest.builder()
                                                .consumer(PagarProductoBackendRequest.Consumer.builder()
                                                                .country("PE").language("ES").modulo("pagarcompra")
                                                                .msgid(UUID.randomUUID().toString())
                                                                .operation("pagarProductoDeCompra").system("APPMICLARO")
                                                                .timestamp(FORMATTER.format(Instant.now()))
                                                                .build())
                                                .build())
                                .build();
        }

        default RegistrarRecargaTCBackendRequest.MessageRequest buildRegistrarRecargaTCBackendRequest(
                        RegistrarRecargaTCRequest request) {
                return RegistrarRecargaTCBackendRequest.MessageRequest.builder()
                                .header(buildRegistrarRecargaTCHeader())
                                .body(RegistrarRecargaTCBackendRequest.Body.builder()
                                                .requestRegistrarRecargaTC(
                                                                RegistrarRecargaTCBackendRequest.RequestRegistrarRecargaTC
                                                                                .builder()
                                                                                .msisdn(request.getMsisdn())
                                                                                .tipoLinea(request.getTipoLinea())
                                                                                .pconId(request.getPconId())
                                                                                .tmCode(request.getTmCode())
                                                                                .prepagoCode(request.getPrepagoCode())
                                                                                .monto(request.getMonto())
                                                                                .email(request.getEmail())
                                                                                .codigoCanal(request.getCanal())
                                                                                .build())
                                                .build())
                                .build();
        }

        default FinalizarRecargaTCBackendRequest.MessageRequest buildFinalizarRecargaTCBackendRequest(
                        FinalizarRecargaTCRequest request) {
                return FinalizarRecargaTCBackendRequest.MessageRequest.builder()
                                .header(buildFinalizarRecargaTCHeader())
                                .body(FinalizarRecargaTCBackendRequest.Body.builder()
                                                .requestFinalizarRecargaTC(
                                                                FinalizarRecargaTCBackendRequest.RequestFinalizarRecargaTC
                                                                                .builder()
                                                                                .msisdn(request.getMsisdn())
                                                                                .numeroOrden(request.getNumeroOrden())
                                                                                .motorPagosToken(request
                                                                                                .getMotorPagosToken())
                                                                                .build())
                                                .build())
                                .build();
        }

        default RegistrarRecargaTCBackendRequest.Header buildRegistrarRecargaTCHeader() {
                return RegistrarRecargaTCBackendRequest.Header.builder()
                                .headerRequest(RegistrarRecargaTCBackendRequest.HeaderRequest.builder()
                                                .consumer(RegistrarRecargaTCBackendRequest.Consumer.builder()
                                                                .country("PE").language("ES")
                                                                .modulo("registrarrecargatc")
                                                                .msgid(UUID.randomUUID().toString())
                                                                .operation("registrarRecargaTC").system("APPMICLARO")
                                                                .timestamp(FORMATTER.format(Instant.now()))
                                                                .build())
                                                .build())
                                .build();
        }

        default FinalizarRecargaTCBackendRequest.Header buildFinalizarRecargaTCHeader() {
                return FinalizarRecargaTCBackendRequest.Header.builder()
                                .headerRequest(FinalizarRecargaTCBackendRequest.HeaderRequest.builder()
                                                .consumer(FinalizarRecargaTCBackendRequest.Consumer.builder()
                                                                .country("PE").language("ES")
                                                                .modulo("finalizarrecargatc")
                                                                .msgid(UUID.randomUUID().toString())
                                                                .operation("finalizarRecargaTC").system("APPMICLARO")
                                                                .timestamp(FORMATTER.format(Instant.now()))
                                                                .build())
                                                .build())
                                .build();
        }
}

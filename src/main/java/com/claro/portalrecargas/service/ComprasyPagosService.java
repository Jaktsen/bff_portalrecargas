package com.claro.portalrecargas.service;

import com.claro.portalrecargas.dto.request.ObtenerTipoClienteRequest;
import com.claro.portalrecargas.dto.response.ComunResponse;
import com.claro.portalrecargas.dto.response.ObtenerTipoClienteBody;
import com.claro.portalrecargas.dto.response.ObtenerCategoriaBody;

// ==================== AGREGAR ESTOS IMPORTS ====================
import com.claro.portalrecargas.dto.response.ObtenerCaptchaBody;
import com.claro.portalrecargas.dto.response.ObtenerPaquetesSugeridosBody;
import com.claro.portalrecargas.dto.response.ObtenerSaldoBody;

/**
 * Interfaz para el servicio de Compras y Pagos.
 */
public interface ComprasyPagosService {

        /**
         * Obtiene el tipo de cliente y sus datos de línea.
         * 
         * @param request Datos de la consulta (msisdn, canal)
         * @return Respuesta envuelta en ComunResponse
         */
        ComunResponse<ObtenerTipoClienteBody> obtenerTipoCliente(ObtenerTipoClienteRequest request);

        /**
         * Obtiene las categorías de productos disponibles para el cliente.
         * 
         * @param request Datos de la consulta (msisdn, canal, etc.)
         * @return Lista de categorías envuelta en ComunResponse
         */
        ComunResponse<ObtenerCategoriaBody> obtenerCategoria(
                        com.claro.portalrecargas.dto.request.ObtenerCategoriaRequest request);

        /**
         * Obtiene las ofertas de productos para una categoría específica.
         * 
         * @param request Datos de la consulta (idCategoria, msisdn, etc.)
         * @return Lista de productos envuelta en ComunResponse
         */
        ComunResponse<com.claro.portalrecargas.dto.response.ObtenerOfertasBody> obtenerOfertas(
                        com.claro.portalrecargas.dto.request.ObtenerOfertasRequest request);

        /**
         * Obtiene los métodos de pago disponibles para un producto y cliente.
         * 
         * @param request Datos de la consulta (msisdn, pconId, etc.)
         * @return Lista de métodos de pago envuelta en ComunResponse
         */
        ComunResponse<com.claro.portalrecargas.dto.response.ObtenerMetodosPagoBody> obtenerMetodosdePago(
                        com.claro.portalrecargas.dto.request.ObtenerMetodosPagoRequest request);

        /**
         * Ejecuta el pago de un producto seleccionado.
         * 
         * @param request Datos de la transacción (monto, idMetodoPago, etc.)
         * @return Confirmación de la transacción envuelta en ComunResponse
         */
        ComunResponse<com.claro.portalrecargas.dto.response.PagarProductoCompraBody> pagarProductoCompra(
                        com.claro.portalrecargas.dto.request.PagarProductoRequest request);

        /**
         * Inicia el registro de una recarga con tarjeta de crédito.
         * 
         * @param request Datos básicos para iniciar la transacción
         * @return Token y datos del comercio envueltos en ComunResponse
         */
        ComunResponse<com.claro.portalrecargas.dto.response.RegistrarRecargaTCBody> registrarRecargaTC(
                        com.claro.portalrecargas.dto.request.RegistrarRecargaTCRequest request);

        /**
         * Finaliza una recarga con tarjeta de crédito una vez obtenido el token de
         * pago.
         * 
         * @param request Token de pago y numero de orden
         * @return Resultado final de la transacción envuelto en ComunResponse
         */
        ComunResponse<com.claro.portalrecargas.dto.response.FinalizarRecargaTCBody> finalizarRecargaTC(
                        com.claro.portalrecargas.dto.request.FinalizarRecargaTCRequest request);

        // ==================== NUEVOS MÉTODOS ====================

        /**
         * Obtiene el captcha para validación de seguridad.
         * 
         * @return Captcha envuelto en ComunResponse
         */
        ComunResponse<ObtenerCaptchaBody> obtenerCaptcha();

        /**
         * Obtiene los paquetes sugeridos para un cliente.
         * 
         * @param numLinea Número de línea del cliente
         * @return Lista de paquetes sugeridos envuelta en ComunResponse
         */
        ComunResponse<ObtenerPaquetesSugeridosBody> obtenerPaquetesSugeridos(String numLinea);

        /**
         * Obtiene el saldo disponible del cliente.
         * 
         * @param numLinea Número de línea del cliente
         * @return Saldo del cliente envuelto en ComunResponse
         */
        ComunResponse<ObtenerSaldoBody> obtenerSaldo(String numLinea);
}

package com.claro.portalrecargas.controller;

import com.claro.portalrecargas.dto.request.*;
import com.claro.portalrecargas.dto.response.*;
import com.claro.portalrecargas.service.ComprasyPagosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador para operaciones de Compras y Pagos.
 */
@Slf4j
@Tag(name = "Compras y Pagos", description = "Endpoints para el flujo de compras y recargas")
@RestController
@RequestMapping("/v1/comprasy-pagos")
@RequiredArgsConstructor
public class ComprasyPagosController {

        private final ComprasyPagosService comprasyPagosService;

        @Operation(summary = "Obtener tipo de cliente", description = "Identifica si un cliente es prepago o postpago y obtiene sus datos de línea")
        @PostMapping("/obtener-tipo-cliente")
        public ResponseEntity<ComunResponse<ObtenerTipoClienteBody>> obtenerTipoCliente(
                        @Valid @RequestBody ObtenerTipoClienteRequest request) {
                return ResponseEntity.ok(comprasyPagosService.obtenerTipoCliente(request));
        }

        @Operation(summary = "Obtener tipo de cliente (no autenticado)", description = "Identifica si un cliente es prepago o postpago vía GET (usado por el flow inicial)")
        @GetMapping("/obtener-tipo-cliente-no-autenticado")
        public ResponseEntity<ComunResponse<ObtenerTipoClienteBody>> obtenerTipoClienteNoAutenticadoGet(
                        @RequestParam(name = "num", required = false) String num,
                        @RequestParam(name = "canal", required = false) String canal) {

                log.info("Receiving obtenerTipoClienteNoAutenticadoGet - num: {}, canal: {}", num, canal);

                // Normalizar número: Prepend 51 si tiene 9 dígitos
                String fullNum = (num != null && num.length() == 9) ? "51" + num : num;

                ObtenerTipoClienteRequest request = ObtenerTipoClienteRequest.builder()
                                .numLinea(fullNum)
                                .canal(canal != null ? canal : "1") // Default canal 1
                                .build();
                return ResponseEntity.ok(comprasyPagosService.obtenerTipoCliente(request));
        }

        @Operation(summary = "Obtener categorías", description = "Lista las categorías de productos disponibles para la compra/recarga")
        @PostMapping("/obtener-categoria")
        public ResponseEntity<ComunResponse<ObtenerCategoriaBody>> obtenerCategoria(
                        @Valid @RequestBody ObtenerCategoriaRequest request) {
                return ResponseEntity.ok(comprasyPagosService.obtenerCategoria(request));
        }

        @Operation(summary = "Obtener ofertas", description = "Lista los productos disponibles para una categoría específica")
        @PostMapping("/obtener-ofertas")
        public ResponseEntity<ComunResponse<ObtenerOfertasBody>> obtenerOfertas(
                        @Valid @RequestBody ObtenerOfertasRequest request) {
                return ResponseEntity.ok(comprasyPagosService.obtenerOfertas(request));
        }

        @Operation(summary = "Obtener ofertas (GET)", description = "Lista los productos disponibles para una categoría específica vía GET")
        @GetMapping("/obtener-ofertas")
        public ResponseEntity<ComunResponse<ObtenerOfertasBody>> obtenerOfertasGet(
                        @RequestParam(name = "msisdn", required = false) String msisdn,
                        @RequestParam(name = "idCategoria", required = false) String idCategoria,
                        @RequestParam(name = "canal", required = false) String canal) {

                log.info("Receiving obtenerOfertasGet - msisdn: {}, idCategoria: {}", msisdn, idCategoria);

                ObtenerOfertasRequest request = ObtenerOfertasRequest.builder()
                                .msisdn(msisdn)
                                .idCategoria(idCategoria)
                                .canal(canal != null ? canal : "1")
                                .build();

                return ResponseEntity.ok(comprasyPagosService.obtenerOfertas(request));
        }

        @Operation(summary = "Obtener métodos de pago", description = "Lista los métodos de pago disponibles para el cliente y producto")
        @PostMapping("/obtener-metodos-pago")
        public ResponseEntity<ComunResponse<ObtenerMetodosPagoBody>> obtenerMetodosdePago(
                        @Valid @RequestBody ObtenerMetodosPagoRequest request) {
                return ResponseEntity.ok(comprasyPagosService.obtenerMetodosdePago(request));
        }

        @Operation(summary = "Pagar producto", description = "Realiza el pago de un paquete o recarga seleccionada")
        @PostMapping("/pagar-producto")
        public ResponseEntity<ComunResponse<PagarProductoCompraBody>> pagarProductoCompra(
                        @Valid @RequestBody PagarProductoRequest request) {
                return ResponseEntity.ok(comprasyPagosService.pagarProductoCompra(request));
        }

        @Operation(summary = "Registrar recarga TC", description = "Inicia el flujo de recarga con tarjeta de crédito obteniendo el token de pasarela")
        @PostMapping("/registrar-recarga-tc")
        public ResponseEntity<ComunResponse<RegistrarRecargaTCBody>> registrarRecargaTC(
                        @Valid @RequestBody RegistrarRecargaTCRequest request) {
                return ResponseEntity.ok(comprasyPagosService.registrarRecargaTC(request));
        }

        @Operation(summary = "Finalizar recarga TC", description = "Finaliza el flujo de recarga con tarjeta de crédito confirmando la transacción con el token de pasarela")
        @PostMapping("/finalizar-recarga-tc")
        public ResponseEntity<ComunResponse<FinalizarRecargaTCBody>> finalizarRecargaTC(
                        @Valid @RequestBody FinalizarRecargaTCRequest request) {
                return ResponseEntity.ok(comprasyPagosService.finalizarRecargaTC(request));
        }

        // ==================== NUEVOS ENDPOINTS ====================

        @Operation(summary = "Obtener captcha", description = "Obtiene el captcha para validación de seguridad")
        @GetMapping("/obtener-captcha")
        public ResponseEntity<ComunResponse<ObtenerCaptchaBody>> obtenerCaptcha() {
                log.info("Receiving obtenerCaptcha");
                return ResponseEntity.ok(comprasyPagosService.obtenerCaptcha());
        }

        @Operation(summary = "Obtener paquetes sugeridos", description = "Obtiene paquetes sugeridos para el cliente")
        @GetMapping("/obtener-paquetes-sugeridos")
        public ResponseEntity<ComunResponse<ObtenerPaquetesSugeridosBody>> obtenerPaquetesSugeridos(
                        @RequestParam(name = "numLinea", required = false) String numLinea) {
                log.info("Receiving obtenerPaquetesSugeridos - numLinea: {}", numLinea);
                return ResponseEntity.ok(comprasyPagosService.obtenerPaquetesSugeridos(numLinea));
        }

        @Operation(summary = "Obtener saldo", description = "Obtiene el saldo disponible del cliente")
        @GetMapping("/obtener-saldo")
        public ResponseEntity<ComunResponse<ObtenerSaldoBody>> obtenerSaldo(
                        @RequestParam(name = "numLinea", required = false) String numLinea) {
                log.info("Receiving obtenerSaldo - numLinea: {}", numLinea);
                return ResponseEntity.ok(comprasyPagosService.obtenerSaldo(numLinea));
        }

}
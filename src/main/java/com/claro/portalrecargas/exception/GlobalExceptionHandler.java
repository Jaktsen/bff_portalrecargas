package com.claro.portalrecargas.exception;

import com.claro.portalrecargas.dto.response.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Manejador global de excepciones para el BFF.
 * Convierte excepciones en respuestas HTTP estandarizadas.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
            MethodArgumentNotValidException ex,
            WebRequest request) {

        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.toList());

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(Instant.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Validation Error")
                .message("Errores de validación en la solicitud")
                .details(errors)
                .path(getPath(request))
                .build();

        log.warn("Validation error: {}", errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(Backend4xxException.class)
    public ResponseEntity<ErrorResponse> handleBackend4xxException(
            Backend4xxException ex,
            WebRequest request) {

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(Instant.now())
                .status(ex.getStatusCode())
                .error("Backend Client Error")
                .message("Error en servicio backend: " + ex.getService())
                .details(List.of(ex.getMessage()))
                .path(getPath(request))
                .build();

        log.error("Backend 4xx error: service={}, status={}, message={}",
                ex.getService(), ex.getStatusCode(), ex.getMessage());

        // Propagar mismo código de error
        return ResponseEntity.status(ex.getStatusCode()).body(errorResponse);
    }

    @ExceptionHandler(Backend5xxException.class)
    public ResponseEntity<ErrorResponse> handleBackend5xxException(
            Backend5xxException ex,
            WebRequest request) {

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(Instant.now())
                .status(HttpStatus.BAD_GATEWAY.value())
                .error("Backend Server Error")
                .message("Error interno en servicio backend: " + ex.getService())
                .path(getPath(request))
                .build();

        log.error("Backend 5xx error: service={}, status={}, message={}",
                ex.getService(), ex.getStatusCode(), ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(errorResponse);
    }

    @ExceptionHandler(BackendTimeoutException.class)
    public ResponseEntity<ErrorResponse> handleBackendTimeoutException(
            BackendTimeoutException ex,
            WebRequest request) {

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(Instant.now())
                .status(HttpStatus.GATEWAY_TIMEOUT.value())
                .error("Gateway Timeout")
                .message("Timeout al conectar con servicio backend: " + ex.getService())
                .path(getPath(request))
                .build();

        log.error("Backend timeout: service={}", ex.getService());
        return ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT).body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(
            Exception ex,
            WebRequest request) {

        ErrorResponse errorResponse = ErrorResponse.builder()
                .timestamp(Instant.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error("Internal Server Error")
                .message("Error inesperado en el BFF")
                .path(getPath(request))
                .build();

        log.error("Unexpected error", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    private String getPath(WebRequest request) {
        return request.getDescription(false).replace("uri=", "");
    }
}

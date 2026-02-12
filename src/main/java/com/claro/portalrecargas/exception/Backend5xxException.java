package com.claro.portalrecargas.exception;

/**
 * Excepción para errores 5xx del backend (errores del servidor).
 */
public class Backend5xxException extends BackendServiceException {

    public Backend5xxException(String message, int statusCode, String service) {
        super(message, statusCode, service);
    }

    public Backend5xxException(String message, int statusCode, String service, Throwable cause) {
        super(message, statusCode, service, cause);
    }
}

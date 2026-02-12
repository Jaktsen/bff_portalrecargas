package com.claro.portalrecargas.exception;

/**
 * Excepción para errores 4xx del backend (errores del cliente).
 */
public class Backend4xxException extends BackendServiceException {

    public Backend4xxException(String message, int statusCode, String service) {
        super(message, statusCode, service);
    }

    public Backend4xxException(String message, int statusCode, String service, Throwable cause) {
        super(message, statusCode, service, cause);
    }
}

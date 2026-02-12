package com.claro.portalrecargas.exception;

import lombok.Getter;

/**
 * Excepción base para errores al comunicarse con servicios backend.
 */
@Getter
public class BackendServiceException extends RuntimeException {

    private final int statusCode;
    private final String service;

    public BackendServiceException(String message, int statusCode, String service) {
        super(message);
        this.statusCode = statusCode;
        this.service = service;
    }

    public BackendServiceException(String message, int statusCode, String service, Throwable cause) {
        super(message, cause);
        this.statusCode = statusCode;
        this.service = service;
    }
}

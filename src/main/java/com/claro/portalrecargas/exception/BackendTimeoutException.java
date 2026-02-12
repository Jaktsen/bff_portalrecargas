package com.claro.portalrecargas.exception;

/**
 * Excepción para timeouts al conectar con backend.
 */
public class BackendTimeoutException extends BackendServiceException {

    public BackendTimeoutException(String service) {
        super("Timeout al conectar con " + service, 504, service);
    }

    public BackendTimeoutException(String service, Throwable cause) {
        super("Timeout al conectar con " + service, 504, service, cause);
    }
}

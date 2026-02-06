package com.example.productos_api.exception;


/**
 * Excepción personalizada para errores de lógica de negocio
 * Se lanza cuando se viola una regla de negocio
 */
public class BusinessException extends RuntimeException {

    /**
     * Constructor con mensaje personalizado
     */
    public BusinessException(String mensaje) {
        super(mensaje);
    }

    /**
     * Constructor con mensaje y causa
     */
    public BusinessException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
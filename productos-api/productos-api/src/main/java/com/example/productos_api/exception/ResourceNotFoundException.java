package com.example.productos_api.exception;

/**
 * Excepción personalizada para cuando no se encuentra un recurso
 * Se lanza cuando se intenta acceder a una entidad que no existe
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructor con mensaje personalizado
     */
    public ResourceNotFoundException(String mensaje) {
        super(mensaje);
    }

    /**
     * Constructor con mensaje y causa
     */
    public ResourceNotFoundException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    /**
     * Constructor con formato de mensaje
     */
    public ResourceNotFoundException(String recurso, String campo, Object valor) {
        super(String.format("%s no encontrado con %s: '%s'", recurso, campo, valor));
    }
}
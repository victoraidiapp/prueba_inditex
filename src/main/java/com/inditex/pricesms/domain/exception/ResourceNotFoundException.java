package com.inditex.pricesms.domain.exception;

/**
 * Excepción lanzada cuando un recurso no se encuentra en el dominio.
 */
public class ResourceNotFoundException extends DomainException {

    public ResourceNotFoundException(String resourceName, String identifier) {
        super(String.format("%s no encontrado: %s", resourceName, identifier));
    }

    public ResourceNotFoundException(String message) {
        super(message);
    }
}

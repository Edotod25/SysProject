package com.sistinf.coursehub.exception;

public class ResourceNotFoundException extends RuntimeException {
    /*
     * TODO Step-by-step
     * 1) Estendere ApiException con status 404.
     * 2) Centralizzare messaggi not found.
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

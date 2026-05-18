package com.sistinf.coursehub.exception;

public class ResourceNotFoundException extends ApiException {
    private static final int STATUS = 404;
    private static final String ERROR = "NOT_FOUND";

    public ResourceNotFoundException(String message) {
        super(STATUS, ERROR, message);
    }

    public ResourceNotFoundException(String resourceName, Long id) {
        super(STATUS, ERROR, String.format("%s with id %d not found", resourceName, id));
    }
}

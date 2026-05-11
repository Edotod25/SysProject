package com.sistinf.coursehub.exception;

public final class GlobalExceptionHandler {
    private GlobalExceptionHandler() {
    }

    /*
     * TODO Step-by-step
     * 1) Ricevere Throwable.
     * 2) Mappare ApiException -> status personalizzato.
     * 3) Mappare errori generici -> 500.
     * 4) Restituire coppia (httpStatus + ApiError).
     */
    public static Object toErrorResponse(Throwable throwable) {
        throw new UnsupportedOperationException("TODO: implementare GlobalExceptionHandler");
    }
}

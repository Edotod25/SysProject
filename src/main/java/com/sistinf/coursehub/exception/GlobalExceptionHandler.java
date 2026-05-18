package com.sistinf.coursehub.exception;

import java.time.LocalDateTime;
import java.util.Map;

public final class GlobalExceptionHandler {
    private GlobalExceptionHandler() {
    }

    public static Map<String, Object> toErrorResponse(Throwable throwable) {
        int httpStatus = 500;
        String errorType = "INTERNAL_SERVER_ERROR";
        String message = "Errore interno al server";

        if (throwable instanceof ApiException e) {
            httpStatus = e.getStatus();
            errorType = e.getError();
            message = e.getMessage();
        } else {
            message = throwable.getMessage() != null ? throwable.getMessage() : "Errore sconosciuto";
        }

        ApiError apiError = new ApiError(LocalDateTime.now(), httpStatus, errorType , message);

        return Map.of("status", httpStatus,"body", apiError);
    }
}

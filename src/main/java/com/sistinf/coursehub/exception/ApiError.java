package com.sistinf.coursehub.exception;

import java.time.LocalDateTime;

public record ApiError(LocalDateTime timestamp, int status, String error, String message) {
    /*
     * TODO Step-by-step
     * 1) Usare payload unico per tutti gli errori API.
     */
}

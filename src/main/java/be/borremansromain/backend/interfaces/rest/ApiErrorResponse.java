package be.borremansromain.backend.interfaces.rest;

import java.time.Instant;

public record ApiErrorResponse(
        int status,
        String message,
        String path,
        Instant timestamp
) {
}
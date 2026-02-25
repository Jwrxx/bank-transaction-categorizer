package com.example.transactioncategorizer.error;

import java.time.Instant;
import java.util.Map;

public class ApiError {

    private final String message;
    private final int status;
    private final Instant timestamp;
    private final Map<String, String> fieldErrors;

    public ApiError(String message, int status, Map<String, String> fieldErrors) {
        this.message = message;
        this.status = status;
        this.timestamp = Instant.now();
        this.fieldErrors = fieldErrors;
    }

    public String getMessage() { return message; }
    public int getStatus() { return status; }
    public Instant getTimestamp() { return timestamp; }
    public Map<String, String> getFieldErrors() { return fieldErrors; }

}

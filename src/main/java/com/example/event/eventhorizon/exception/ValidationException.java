package com.example.event.eventhorizon.exception;

public class ValidationException extends EventException {
    public ValidationException(String message) {
        super("VALIDATION_ERROR", message);
    }
}

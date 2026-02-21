package com.example.event.eventhorizon.exception;

public class ConflictException extends EventException {
    public ConflictException(String message) {
        super("CONFLICT", message);
    }
}

package com.example.event.eventhorizon.exception;

import com.example.event.eventhorizon.model.dto.error.ErrorDto;

import java.util.List;

public class EntityNotFoundException extends EventException {

    public EntityNotFoundException(String errorCode, String errorMessage) {
        super(errorCode, errorMessage);
    }

    public EntityNotFoundException(String errorMessage) {
        super("NOT_FOUND", errorMessage);
    }

    public EntityNotFoundException(List<ErrorDto> errors) {
        super(errors);
    }
}

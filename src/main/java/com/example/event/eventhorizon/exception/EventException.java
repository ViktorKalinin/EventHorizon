package com.example.event.eventhorizon.exception;

import com.example.event.eventhorizon.model.dto.error.ErrorDto;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class EventException extends RuntimeException {

    @Getter
    private final List<ErrorDto> errors;

    public EventException(String errorCode, String errorMessage) {
        super(errorMessage);
        this.errors = List.of(new ErrorDto(errorCode, errorMessage));
    }

    public EventException(List<ErrorDto> errors) {
        super(errors.stream().map(ErrorDto::getErrorMessage).reduce((a, b) -> a + "; " + b).orElse("Event exception"));
        this.errors = errors;
    }

    public EventException(String message) {
        super(message);
        this.errors = new ArrayList<>();
    }
}

package com.example.event.eventhorizon.exception;

import com.example.event.eventhorizon.model.dto.error.ErrorDto;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public sealed class EventException extends RuntimeException permits EntityNotFoundException {
    
    @Getter
    public List<ErrorDto> errors;
    
    public EventException(String errorCode, String errorMessage) {
        super(errorMessage);
        this.errors = List.of(new ErrorDto(errorCode, errorMessage));
    }
    
    public EventException(List<ErrorDto> errors) {
        super(errors.stream().map(error -> String.format("[%s %s]", error.getErrorCode(), error.getErrorMessage())).collect(Collectors.joining(",")));
        this.errors = errors;
    }

    public EventException(String errorCode, String errorMessage, Throwable cause) {
        super(errorMessage, cause);
        this.errors = List.of(new ErrorDto(errorCode, errorMessage));
    }

    public EventException(String errorMessage, Throwable cause) {
        super(errorMessage, cause);
        this.errors = new ArrayList<>();
    }

    public EventException(String errorMessage) {
         super(errorMessage);
    }
}

package com.example.event.eventhorizon.advice;

import com.example.event.eventhorizon.exception.EntityNotFoundException;
import com.example.event.eventhorizon.exception.EventException;
import com.example.event.eventhorizon.model.dto.error.ApiErrorResponse;
import com.example.event.eventhorizon.model.dto.error.ErrorDto;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class EventExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(EntityNotFoundException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage(), ex.getErrors(), request.getRequestURI());
    }

    @ExceptionHandler(EventException.class)
    public ResponseEntity<ApiErrorResponse> handleEventException(EventException ex, HttpServletRequest request) {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage(), ex.getErrors(), request.getRequestURI());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        List<ErrorDto> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(this::toError)
                .collect(Collectors.toList());
        return buildResponse(HttpStatus.BAD_REQUEST, "Request validation failed", errors, request.getRequestURI());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleUnhandled(Exception ex, HttpServletRequest request) {
        log.error("Unhandled exception", ex);
        return buildResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal server error",
                List.of(new ErrorDto("INTERNAL_ERROR", ex.getMessage())),
                request.getRequestURI());
    }

    private ErrorDto toError(FieldError fieldError) {
        return new ErrorDto("VALIDATION_ERROR", fieldError.getField() + ": " + fieldError.getDefaultMessage());
    }

    private ResponseEntity<ApiErrorResponse> buildResponse(
            HttpStatus status,
            String message,
            List<ErrorDto> errors,
            String path) {
        ApiErrorResponse response = ApiErrorResponse.builder()
                .status(status.value())
                .message(message)
                .errors(errors)
                .path(path)
                .timestamp(ZonedDateTime.now())
                .build();
        return ResponseEntity.status(status).body(response);
    }
}

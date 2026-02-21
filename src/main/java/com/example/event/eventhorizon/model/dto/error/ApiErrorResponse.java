package com.example.event.eventhorizon.model.dto.error;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.ZonedDateTime;
import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class ApiErrorResponse {
    private String message;
    private int status;
    private ZonedDateTime timestamp;
    private String path;
    private List<ErrorDto> errors;
}

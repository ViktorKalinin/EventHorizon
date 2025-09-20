package com.example.event.eventhorizon.model.dto.error;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
@EqualsAndHashCode
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorDto {
    @Schema(description = "Описание ошибки", example = "Не удалось найти объект")
    private String errorMessage;

    @Schema(description = "Код ошибки", example = "404")
    private String errorCode;
}

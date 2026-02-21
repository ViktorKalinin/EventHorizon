package com.example.event.eventhorizon.model.dto;

import com.example.event.eventhorizon.model.enums.SprintStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SprintDto {
    private Long sprintId;

    @NotBlank
    private String sprintName;

    private String goal;

    @NotNull
    @FutureOrPresent
    private LocalDate startDate;

    @NotNull
    @FutureOrPresent
    private LocalDate endDate;

    @NotNull
    private SprintStatus status;

    @NotNull
    private Long projectId;
}

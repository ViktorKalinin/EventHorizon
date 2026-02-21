package com.example.event.eventhorizon.model.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskFilterDto {
    private String status;
    private Long assigneeId;
    private LocalDateTime deadlineFrom;
    private LocalDateTime deadlineTo;
    private Long projectId;
    private Long sprintId;
    private String priority;
    private Boolean onlyUncompleted;

    @NotNull
    @Builder.Default
    private Integer page = 0;

    @NotNull
    @Builder.Default
    private Integer size = 20;
}

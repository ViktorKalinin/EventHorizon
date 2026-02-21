package com.example.event.eventhorizon.model.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectProgressDto {
    private Long projectId;
    private Integer progressPercent;
}

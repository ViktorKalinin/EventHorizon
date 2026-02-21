package com.example.event.eventhorizon.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Burn-down chart point")
public class BurndownPointDto {
    private LocalDate date;
    private Integer remainingStoryPoints;
}

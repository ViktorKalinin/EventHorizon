package com.example.event.eventhorizon.model.valueobject;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.ZonedDateTime;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UpdateData {

    @Column(name = "changed_by")
    private Long changedBy;

    @Column(name = "changed_at")
    private ZonedDateTime changedAt;
}

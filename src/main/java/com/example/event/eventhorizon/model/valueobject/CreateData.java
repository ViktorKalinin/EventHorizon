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
public class CreateData {

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "created_at")
    private ZonedDateTime createdAt;
}

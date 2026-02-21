package com.example.event.eventhorizon.model.entity;

import com.example.event.eventhorizon.model.valueobject.CreateData;
import com.example.event.eventhorizon.model.valueobject.UpdateData;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "projects")
public class ProjectEntity {

    @Id
    @Column(name = "project_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long projectId;

    @Column(name = "project_name", nullable = false)
    private String projectName;

    @Column(name = "description")
    private String description;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "project")
    private Set<TaskEntity> tasks = new HashSet<>();

    @Column(name = "is_archived", nullable = false)
    private Boolean isArchived = Boolean.FALSE;

    @Embedded
    private CreateData createData;

    @Embedded
    private UpdateData updateData;
}

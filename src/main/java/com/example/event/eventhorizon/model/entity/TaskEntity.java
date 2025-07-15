package com.example.event.eventhorizon.model.entity;

import com.example.event.eventhorizon.model.enums.TaskPriority;
import com.example.event.eventhorizon.model.enums.TaskStatus;
import com.example.event.eventhorizon.model.valueobject.CreateData;
import com.example.event.eventhorizon.model.valueobject.UpdateData;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "task")
public class TaskEntity {

    @Id
    @Column(name = "task_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private UUID taskId;

    @Column(name = "title")
    private String title;

    @Column(name = "title")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority")
    private TaskPriority priority;

    @Column(name = "status")
    private TaskStatus status;

    private Long assignedBy;

    @ManyToOne
    @JoinColumn(name = "project_id", referencedColumnName = "task_id")
    private ProjectEntity project;

    @Embedded
    private CreateData createData;

    @Embedded
    private UpdateData updateData;
}

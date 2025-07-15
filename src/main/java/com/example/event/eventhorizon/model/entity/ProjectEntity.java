package com.example.event.eventhorizon.model.entity;

import com.example.event.eventhorizon.model.valueobject.CreateData;
import com.example.event.eventhorizon.model.valueobject.UpdateData;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "project")
public class ProjectEntity {

    @Id
    @Column(name = "project_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long project_id;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, mappedBy = "project")
    private Set<TaskEntity> tasks;

    @Embedded
    private CreateData createData;

    @Embedded
    private UpdateData updateData;

}

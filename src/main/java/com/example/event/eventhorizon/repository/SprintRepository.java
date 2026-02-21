package com.example.event.eventhorizon.repository;

import com.example.event.eventhorizon.model.entity.SprintEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SprintRepository extends JpaRepository<SprintEntity, Long> {
    Page<SprintEntity> findByProjectProjectId(Long projectId, Pageable pageable);
}

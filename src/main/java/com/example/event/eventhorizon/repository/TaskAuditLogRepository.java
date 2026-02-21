package com.example.event.eventhorizon.repository;

import com.example.event.eventhorizon.model.entity.TaskAuditLogEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskAuditLogRepository extends JpaRepository<TaskAuditLogEntity, Long> {
    Page<TaskAuditLogEntity> findByTaskTaskIdOrderByCreatedAtDesc(Long taskId, Pageable pageable);
}

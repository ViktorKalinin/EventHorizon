package com.example.event.eventhorizon.repository;

import com.example.event.eventhorizon.model.entity.TaskAttachmentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskAttachmentRepository extends JpaRepository<TaskAttachmentEntity, Long> {
    Page<TaskAttachmentEntity> findByTaskTaskId(Long taskId, Pageable pageable);
}

package com.example.event.eventhorizon.repository;

import com.example.event.eventhorizon.model.entity.TaskCommentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskCommentRepository extends JpaRepository<TaskCommentEntity, Long> {
    Page<TaskCommentEntity> findByTaskTaskIdOrderByCreatedAtDesc(Long taskId, Pageable pageable);
}

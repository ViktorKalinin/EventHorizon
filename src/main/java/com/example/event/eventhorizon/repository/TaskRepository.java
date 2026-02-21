package com.example.event.eventhorizon.repository;

import com.example.event.eventhorizon.model.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Long>, JpaSpecificationExecutor<TaskEntity> {
    List<TaskEntity> findByParentTaskTaskId(Long parentTaskId);

    List<TaskEntity> findByProjectProjectId(Long projectId);

    long countByParentTaskTaskId(Long parentTaskId);

    long countByParentTaskTaskIdAndStatusIn(Long parentTaskId, List<com.example.event.eventhorizon.model.enums.TaskStatus> statuses);

    List<TaskEntity> findBySprintSprintId(Long sprintId);

    List<TaskEntity> findByProjectProjectIdAndParentTaskIsNull(Long projectId);

    List<TaskEntity> findByAssignedToUserIdAndDeadlineBetweenAndStatusNot(
            Long assigneeId, LocalDateTime from, LocalDateTime to, com.example.event.eventhorizon.model.enums.TaskStatus status);

    List<TaskEntity> findBySprintSprintIdAndCompletedAtLessThanEqual(Long sprintId, LocalDateTime time);
}

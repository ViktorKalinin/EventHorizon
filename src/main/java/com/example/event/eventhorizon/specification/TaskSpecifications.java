package com.example.event.eventhorizon.specification;

import com.example.event.eventhorizon.model.dto.TaskFilterDto;
import com.example.event.eventhorizon.model.entity.TaskEntity;
import com.example.event.eventhorizon.model.enums.TaskPriority;
import com.example.event.eventhorizon.model.enums.TaskStatus;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

public final class TaskSpecifications {

    private TaskSpecifications() {
    }

    public static Specification<TaskEntity> byFilter(TaskFilterDto filter) {
        return Specification.where(byStatus(filter.getStatus()))
                .and(byAssignee(filter.getAssigneeId()))
                .and(byDeadlineFrom(filter.getDeadlineFrom()))
                .and(byDeadlineTo(filter.getDeadlineTo()))
                .and(byProjectId(filter.getProjectId()))
                .and(bySprintId(filter.getSprintId()))
                .and(byPriority(filter.getPriority()))
                .and(onlyUncompleted(filter.getOnlyUncompleted()));
    }

    public static Specification<TaskEntity> byStatus(String status) {
        if (!StringUtils.hasText(status)) {
            return null;
        }
        TaskStatus normalized = TaskStatus.valueOf(status.toUpperCase());
        return (root, query, cb) -> cb.equal(root.get("status"), normalized);
    }

    public static Specification<TaskEntity> byPriority(String priority) {
        if (!StringUtils.hasText(priority)) {
            return null;
        }
        TaskPriority normalized = TaskPriority.valueOf(priority.toUpperCase());
        return (root, query, cb) -> cb.equal(root.get("priority"), normalized);
    }

    public static Specification<TaskEntity> byAssignee(Long assigneeId) {
        if (assigneeId == null) {
            return null;
        }
        return (root, query, cb) -> cb.equal(root.get("assignedTo").get("userId"), assigneeId);
    }

    public static Specification<TaskEntity> byDeadlineFrom(LocalDateTime from) {
        if (from == null) {
            return null;
        }
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("deadline"), from);
    }

    public static Specification<TaskEntity> byDeadlineTo(LocalDateTime to) {
        if (to == null) {
            return null;
        }
        return (root, query, cb) -> cb.lessThanOrEqualTo(root.get("deadline"), to);
    }

    public static Specification<TaskEntity> byProjectId(Long projectId) {
        if (projectId == null) {
            return null;
        }
        return (root, query, cb) -> cb.equal(root.get("project").get("projectId"), projectId);
    }

    public static Specification<TaskEntity> bySprintId(Long sprintId) {
        if (sprintId == null) {
            return null;
        }
        return (root, query, cb) -> cb.equal(root.get("sprint").get("sprintId"), sprintId);
    }

    public static Specification<TaskEntity> onlyUncompleted(Boolean enabled) {
        if (enabled == null || !enabled) {
            return null;
        }
        return (root, query, cb) -> cb.not(root.get("status").in(TaskStatus.DONE, TaskStatus.CLOSED));
    }
}

--liquibase formatted sql
--changeset codex:indexes_01

CREATE INDEX IF NOT EXISTS idx_tasks_status ON tasks(status);
CREATE INDEX IF NOT EXISTS idx_tasks_assigned_to ON tasks(assigned_to);
CREATE INDEX IF NOT EXISTS idx_tasks_deadline ON tasks(deadline);
CREATE INDEX IF NOT EXISTS idx_tasks_project_id ON tasks(project_id);
CREATE INDEX IF NOT EXISTS idx_tasks_sprint_id ON tasks(sprint_id);
CREATE INDEX IF NOT EXISTS idx_comments_task_created ON task_comments(task_id, created_at DESC);
CREATE INDEX IF NOT EXISTS idx_audit_task_created ON task_audit_logs(task_id, created_at DESC);

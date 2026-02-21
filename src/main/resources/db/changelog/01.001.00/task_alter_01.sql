--liquibase formatted sql
--changeset codex:task_alter_01

ALTER TABLE tasks
    ADD COLUMN IF NOT EXISTS deadline date;
ALTER TABLE tasks
    ADD COLUMN IF NOT EXISTS sprint_id bigint;

DO
$$
BEGIN
    IF
NOT EXISTS (SELECT 1 FROM pg_constraint WHERE conname = 'fk_task_assigned_by_user') THEN
ALTER TABLE tasks
    ADD CONSTRAINT fk_task_assigned_by_user FOREIGN KEY (assigned_by) REFERENCES users (user_id);
END IF;
END $$;

DO
$$
BEGIN
    IF
NOT EXISTS (SELECT 1 FROM pg_constraint WHERE conname = 'fk_task_assigned_to_user') THEN
ALTER TABLE tasks
    ADD CONSTRAINT fk_task_assigned_to_user FOREIGN KEY (assigned_to) REFERENCES users (user_id);
END IF;
END $$;

DO
$$
BEGIN
    IF
NOT EXISTS (SELECT 1 FROM pg_constraint WHERE conname = 'fk_task_sprint') THEN
ALTER TABLE tasks
    ADD CONSTRAINT fk_task_sprint FOREIGN KEY (sprint_id) REFERENCES sprints (sprint_id) ON DELETE SET NULL;
END IF;
END $$;

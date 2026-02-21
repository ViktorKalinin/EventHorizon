--liquibase formatted sql
--changeset codex:task_hierarchy_softdelete_01

ALTER TABLE tasks
    ADD COLUMN IF NOT EXISTS parent_task_id bigint;
ALTER TABLE tasks
    ADD COLUMN IF NOT EXISTS completed_at timestamp without time zone;
ALTER TABLE tasks
    ADD COLUMN IF NOT EXISTS story_points integer;
ALTER TABLE tasks
    ADD COLUMN IF NOT EXISTS deleted boolean not null default false;
ALTER TABLE tasks
    ADD COLUMN IF NOT EXISTS version bigint not null default 0;

ALTER TABLE tasks ALTER COLUMN deadline TYPE timestamp without time zone USING deadline::timestamp;

DO
$$
BEGIN
    IF
NOT EXISTS (SELECT 1 FROM pg_constraint WHERE conname = 'fk_task_parent') THEN
ALTER TABLE tasks
    ADD CONSTRAINT fk_task_parent FOREIGN KEY (parent_task_id) REFERENCES tasks (task_id) ON DELETE SET NULL;
END IF;
END $$;

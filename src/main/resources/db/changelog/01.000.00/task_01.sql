--liquibase formatted sql
--changeset vkalinin:task_01.sql

CREATE TABLE IF NOT EXISTS tasks
(
    task_id     bigint primary key generated always as identity,
    title       text,
    description text,
    project_id  bigint NOT NULL,
    priority    varchar(10),
    status      varchar(16),
    assigned_by bigint,
    assigned_to bigint,
    created_by  bigint,
    created_at  timestamp with time zone,
    changed_by  bigint,
    changed_at  timestamp with time zone,
    CONSTRAINT fk_task_project FOREIGN KEY (project_id) references projects(project_id) ON DELETE CASCADE
);

COMMENT ON TABLE tasks IS 'Задачи';
COMMENT ON COLUMN tasks.task_id IS 'Идентификатор задачи';
COMMENT ON COLUMN tasks.title IS 'Заголовок задачи';
COMMENT ON COLUMN tasks.project_id IS 'Идентификатор проекта';
COMMENT ON COLUMN tasks.description IS 'Описание задачи';
COMMENT ON COLUMN tasks.priority IS 'Приоритетность задачи';
COMMENT ON COLUMN tasks.status IS 'Статус задачи';
COMMENT ON COLUMN tasks.assigned_by IS 'На кого назначена задача';
COMMENT ON COLUMN tasks.created_by IS 'Кем создана задача';
COMMENT ON COLUMN tasks.created_at IS 'Время создания задачи';
COMMENT ON COLUMN tasks.changed_by IS 'Кем обновлена задача';
COMMENT ON COLUMN tasks.changed_at IS 'Время обновления задачи';
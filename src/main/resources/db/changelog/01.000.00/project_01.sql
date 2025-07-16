--liquibase formatted sql
--changeset vkalinin:project_01.sql

CREATE TABLE IF NOT EXISTS projects
(
    project_id         bigint primary key generated always as identity,
    project_name       text,
    description        text,
    is_archived        boolean,
    created_by         bigint,
    created_at         timestamp with time zone,
    changed_by         bigint,
    changed_at         timestamp with time zone
    );

COMMENT ON TABLE projects IS 'Проекты';
COMMENT ON COLUMN projects.project_id IS 'Идентификатор проекта';
COMMENT ON COLUMN projects.project_name IS 'Назавание проекта';
COMMENT ON COLUMN projects.description IS 'Описание проекта';
COMMENT ON COLUMN projects.is_archived IS 'Нахождение в архиве';
COMMENT ON COLUMN projects.created_by IS 'Кем создана задача';
COMMENT ON COLUMN projects.created_at IS 'Время создания задачи';
COMMENT ON COLUMN projects.changed_by IS 'Кем обновлена задача';
COMMENT ON COLUMN projects.changed_at IS 'Время обновления задачи';
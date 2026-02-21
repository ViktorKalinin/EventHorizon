--liquibase formatted sql
--changeset vkalinin:task_01.sql

CREATE TABLE IF NOT EXISTS tasks
(
    task_id
    bigint
    primary
    key
    generated
    always as
    identity,
    title
    text
    not
    null,
    description
    text,
    project_id
    bigint
    not
    null,
    priority
    varchar
(
    16
) not null,
    status varchar
(
    32
) not null,
    assigned_by bigint,
    assigned_to bigint,
    created_by bigint,
    created_at timestamp with time zone,
    changed_by bigint,
    changed_at timestamp with time zone,
                             CONSTRAINT fk_task_project FOREIGN KEY (project_id) references projects
(
    project_id
)
                         ON DELETE CASCADE
    );

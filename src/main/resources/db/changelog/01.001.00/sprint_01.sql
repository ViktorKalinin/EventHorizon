--liquibase formatted sql
--changeset codex:sprint_01

CREATE TABLE IF NOT EXISTS sprints
(
    sprint_id
    bigint
    primary
    key
    generated
    always as
    identity,
    sprint_name
    varchar
(
    255
) not null,
    goal text,
    start_date date not null,
    end_date date not null,
    status varchar
(
    32
) not null,
    project_id bigint not null,
    created_by bigint,
    created_at timestamp with time zone,
    changed_by bigint,
    changed_at timestamp with time zone,
                             CONSTRAINT fk_sprint_project FOREIGN KEY (project_id) REFERENCES projects
(
    project_id
)
                         ON DELETE CASCADE
    );

--liquibase formatted sql
--changeset vkalinin:project_01.sql

CREATE TABLE IF NOT EXISTS projects
(
    project_id
    bigint
    primary
    key
    generated
    always as
    identity,
    project_name
    text
    not
    null,
    description
    text,
    is_archived
    boolean
    not
    null
    default
    false,
    created_by
    bigint,
    created_at
    timestamp
    with
    time
    zone,
    changed_by
    bigint,
    changed_at
    timestamp
    with
    time
    zone
);

--liquibase formatted sql
--changeset codex:user_01

CREATE TABLE IF NOT EXISTS users
(
    user_id
    bigint
    primary
    key
    generated
    always as
    identity,
    username
    varchar
(
    120
) not null unique,
    email varchar
(
    255
) not null unique,
    display_name varchar
(
    255
) not null,
    is_active boolean not null default true,
    created_by bigint,
    created_at timestamp with time zone,
    changed_by bigint,
    changed_at timestamp with time zone
                             );

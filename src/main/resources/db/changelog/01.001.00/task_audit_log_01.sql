--liquibase formatted sql
--changeset codex:task_audit_log_01

CREATE TABLE IF NOT EXISTS task_audit_logs
(
    audit_id
    bigint
    primary
    key
    generated
    always as
    identity,
    task_id
    bigint
    not
    null,
    author_id
    bigint,
    action_type
    varchar
(
    64
) not null,
    field_name varchar
(
    120
),
    old_value text,
    new_value text,
    created_at timestamp with time zone not null,
                             CONSTRAINT fk_task_audit_task FOREIGN KEY (task_id) REFERENCES tasks
(
    task_id
)
                         ON DELETE CASCADE,
    CONSTRAINT fk_task_audit_author FOREIGN KEY
(
    author_id
) REFERENCES users
(
    user_id
)
    );

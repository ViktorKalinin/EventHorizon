--liquibase formatted sql
--changeset codex:task_attachment_01

CREATE TABLE IF NOT EXISTS task_attachments
(
    attachment_id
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
    uploaded_by
    bigint
    not
    null,
    file_name
    varchar
(
    512
) not null,
    content_type varchar
(
    120
),
    size_bytes bigint not null,
    storage_key varchar
(
    1024
) not null,
    storage_url varchar
(
    2048
) not null,
    created_at timestamp with time zone not null,
                             CONSTRAINT fk_attachment_task FOREIGN KEY (task_id) REFERENCES tasks
(
    task_id
)
                         ON DELETE CASCADE,
    CONSTRAINT fk_attachment_user FOREIGN KEY
(
    uploaded_by
) REFERENCES users
(
    user_id
)
    );

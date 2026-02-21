--liquibase formatted sql
--changeset codex:task_comment_01

CREATE TABLE IF NOT EXISTS task_comments
(
    comment_id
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
    bigint
    not
    null,
    comment_text
    text
    not
    null,
    created_at
    timestamp
    with
    time
    zone
    not
    null,
    CONSTRAINT
    fk_task_comments_task
    FOREIGN
    KEY
(
    task_id
) REFERENCES tasks
(
    task_id
) ON DELETE CASCADE,
    CONSTRAINT fk_task_comments_author FOREIGN KEY
(
    author_id
) REFERENCES users
(
    user_id
)
    );

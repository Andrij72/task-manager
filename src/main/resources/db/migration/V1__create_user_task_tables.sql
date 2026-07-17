CREATE TABLE IF NOT EXISTS users
(
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(64) NOT NULL,
    email       VARCHAR(255) NOT NULL UNIQUE,

    created_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE IF NOT EXISTS tasks
    (
    id                BIGSERIAL PRIMARY KEY,
    task_name         VARCHAR(64) NOT NULL,
    task_description  VARCHAR(255),
    user_id           BIGINT NOT NULL,
    status            VARCHAR(32) NOT NULL
        CHECK (status IN ('OPEN', 'DONE', 'CLOSED')),
    created_at        TIMESTAMPTZ NOT NULL DEFAULT now(),

    CONSTRAINT fk_tasks_user
        FOREIGN KEY (user_id)
            REFERENCES users(id)
            ON DELETE CASCADE
);

CREATE INDEX idx_tasks_user_id ON tasks(user_id);
CREATE INDEX idx_tasks_status ON tasks(status);
CREATE INDEX idx_tasks_user_status ON tasks(user_id, status);
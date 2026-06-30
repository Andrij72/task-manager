INSERT INTO users (name, email, created_at)
VALUES
    ('Andrii', 'andrii@test.com', now()),
    ('John Doe', 'john@test.com', now()),
    ('Alice Smith', 'alice@test.com', now());

INSERT INTO tasks (task_name, task_description, user_id, status, created_at)
VALUES
    ('Setup project', 'Create Spring Boot structure', 1, 'OPEN', now()),
    ('Fix bugs', 'Resolve production issues', 1, 'DONE', now()),
    ('Write tests', 'Add unit tests for services', 2, 'OPEN', now()),
    ('Deploy app', 'Deploy to Docker environment', 3, 'CLOSED', now());
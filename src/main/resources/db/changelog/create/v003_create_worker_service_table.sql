CREATE TABLE IF NOT EXISTS worker_service (
    id BIGSERIAL PRIMARY KEY,
    service_name VARCHAR(255) NOT NULL,
    description TEXT NOT NULL
);
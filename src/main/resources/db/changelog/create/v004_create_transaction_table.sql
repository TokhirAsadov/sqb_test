CREATE TABLE IF NOT EXISTS "transaction" (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    service_id BIGINT NOT NULL,
    from_user_id BIGINT NOT NULL,
    to_user_id BIGINT NOT NULL,
    client_transaction_id BIGINT NOT NULL,
    client_id BIGINT NOT NULL,
    amount BIGINT NOT NULL DEFAULT 0,
    status VARCHAR(10),
    generic_params TEXT
);
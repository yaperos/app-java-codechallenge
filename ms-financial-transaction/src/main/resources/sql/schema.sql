CREATE TABLE IF NOT EXISTS financial_transaction (
    id BIGSERIAL PRIMARY KEY,
    transaction_external_id UUID NOT NULL UNIQUE,
    account_external_id_debit UUID NOT NULL,
    account_external_id_credit UUID NOT NULL,
    transaction_type_id INT NOT NULL,
    value DECIMAL(19, 2) NOT NULL,
    status_id INT NOT NULL,
    created_at TIMESTAMP NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_transaction_external_id ON financial_transaction(transaction_external_id);

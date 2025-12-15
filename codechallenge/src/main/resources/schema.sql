CREATE TABLE IF NOT EXISTS transactions (
    transaction_external_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    account_external_id_debit VARCHAR(255),
    account_external_id_credit VARCHAR(255),
    transfer_type_id INTEGER,
    value NUMERIC(19, 2),
    status VARCHAR(50),
    created_at TIMESTAMP
);
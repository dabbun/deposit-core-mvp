CREATE TABLE customer (
    customer_id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    name VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE account (
    account_id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    customer_id BIGINT NOT NULL,
    account_no VARCHAR(20) NOT NULL,
    balance BIGINT NOT NULL DEFAULT 0,
    status VARCHAR(10) NOT NULL DEFAULT 'ACTIVE',
    opened_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    closed_at TIMESTAMP,

    CONSTRAINT fk_account_customer FOREIGN KEY (customer_id) REFERENCES customer(customer_id),
    CONSTRAINT uq_account_account_no UNIQUE (account_no),
    CONSTRAINT ck_account_balance CHECK (balance >= 0),
    CONSTRAINT ck_account_status CHECK ( status IN ('ACTIVE', 'CLOSED'))
);

CREATE TABLE ledger (
    ledger_id BIGINT PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    account_id BIGINT NOT NULL,
    tx_no VARCHAR(30) NOT NULL,
    tx_type VARCHAR(20) NOT NULL,
    amount BIGINT NOT NULL,
    balance_after BIGINT NOT NULL,
    counterparty_account_no VARCHAR(20),
    transacted_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_ledger_account FOREIGN KEY (account_id) REFERENCES account(account_id),
    CONSTRAINT ck_ledger_tx_type CHECK ( tx_type IN ('DEPOSIT', 'WITHDRAW', 'TRANSFER_OUT', 'TRANSFER_IN')),
    CONSTRAINT ck_ledger_amount CHECK ( amount > 0 ),
    CONSTRAINT ck_ledger_balance_after CHECK ( balance_after >= 0 )
);

CREATE TABLE idempotency_key (
    idempotency_key VARCHAR(64) PRIMARY KEY,
    request_hash VARCHAR(64) NOT NULL,
    tx_no VARCHAR(30),
    status VARCHAR(20) NOT NULL DEFAULT 'PROCESSING',
    response_code INTEGER,
    response_body TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT ck_idempotency_key_status CHECK ( status IN ('PROCESSING', 'COMPLETED'))
);

CREATE INDEX idx_ledger_account_id_transacted_at ON ledger (account_id, transacted_at);
CREATE INDEX idx_ledger_tx_no ON ledger (tx_no);
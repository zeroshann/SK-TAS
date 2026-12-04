-- Expense receipt storage schema

USE sktas_db;

CREATE TABLE IF NOT EXISTS receipts (

    receipt_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    expense_id BIGINT NOT NULL,
    uploaded_by BIGINT NOT NULL,

    file_name VARCHAR(255) NOT NULL,
    content_type VARCHAR(100) NOT NULL,
    file_size BIGINT NOT NULL,
    file_data MEDIUMBLOB NOT NULL,

    uploaded_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_receipt_expense
        FOREIGN KEY (expense_id)
        REFERENCES expenses(expense_id)
        ON DELETE RESTRICT,

    CONSTRAINT fk_receipt_user
        FOREIGN KEY (uploaded_by)
        REFERENCES users(user_id)
        ON DELETE RESTRICT,

    CONSTRAINT chk_receipt_size
        CHECK (file_size BETWEEN 1 AND 5242880)
);

-- User account and authentication schema
-- Run against an existing sktas_db database.
-- Execute only once.

USE sktas_db;

CREATE TABLE IF NOT EXISTS users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(254) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT chk_user_role CHECK (
        role IN (
            'CHAIRPERSON',
            'TREASURER',
            'SECRETARY',
            'KAGAWAD',
            'RESIDENT'
        )
    )
);

ALTER TABLE users
ADD COLUMN session_version BIGINT NOT NULL DEFAULT 0;

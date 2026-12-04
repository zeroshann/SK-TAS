-- Resident project suggestion schema

USE sktas_db;

CREATE TABLE IF NOT EXISTS suggestions (

    suggestion_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    resident_id BIGINT NOT NULL,

    title VARCHAR(150) NOT NULL,

    description TEXT NOT NULL,

    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',

    rejection_reason VARCHAR(500),

    reviewed_by BIGINT,

    created_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    reviewed_at TIMESTAMP NULL,

    CONSTRAINT fk_suggestion_resident
        FOREIGN KEY (resident_id)
        REFERENCES users(user_id)
        ON DELETE RESTRICT,

    CONSTRAINT fk_suggestion_reviewer
        FOREIGN KEY (reviewed_by)
        REFERENCES users(user_id)
        ON DELETE RESTRICT,

    CONSTRAINT chk_suggestion_status
        CHECK (
            status IN (
                'PENDING',
                'APPROVED',
                'REJECTED'
            )
        )
);

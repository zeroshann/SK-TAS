-- Community suggestion voting schema

USE sktas_db;

CREATE TABLE IF NOT EXISTS suggestion_votes (

    vote_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    suggestion_id BIGINT NOT NULL,

    resident_id BIGINT NOT NULL,

    created_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_vote_suggestion
        FOREIGN KEY (suggestion_id)
        REFERENCES suggestions(suggestion_id)
        ON DELETE RESTRICT,

    CONSTRAINT fk_vote_resident
        FOREIGN KEY (resident_id)
        REFERENCES users(user_id)
        ON DELETE RESTRICT,

    CONSTRAINT uq_suggestion_resident
        UNIQUE (suggestion_id, resident_id)
);

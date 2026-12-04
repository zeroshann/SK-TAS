-- Project feedback and rating schema

USE sktas_db;

CREATE TABLE IF NOT EXISTS feedback (

    feedback_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    project_id BIGINT NOT NULL,

    resident_id BIGINT NOT NULL,

    rating INT NOT NULL,

    comment VARCHAR(1000),

    created_at TIMESTAMP NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_feedback_project
        FOREIGN KEY (project_id)
        REFERENCES projects(project_id)
        ON DELETE RESTRICT,

    CONSTRAINT fk_feedback_resident
        FOREIGN KEY (resident_id)
        REFERENCES users(user_id)
        ON DELETE RESTRICT,

    CONSTRAINT chk_feedback_rating
        CHECK (rating BETWEEN 1 AND 5),

    CONSTRAINT uq_project_resident_feedback
        UNIQUE (project_id, resident_id)
);

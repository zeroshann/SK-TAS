package com.skrrt.sktas.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "suggestion_votes",
        uniqueConstraints = {
            @UniqueConstraint(
                    name = "uq_suggestion_resident",
                    columnNames = {
                        "suggestion_id",
                        "resident_id"
                    }
            )
        }
)
public class SuggestionVote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vote_id")
    private Long voteId;

    @Column(name = "suggestion_id", nullable = false)
    private Long suggestionId;

    @Column(name = "resident_id", nullable = false)
    private Long residentId;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    protected SuggestionVote() {
    }

    public SuggestionVote(
            Long suggestionId,
            Long residentId) {

        this.suggestionId = suggestionId;
        this.residentId = residentId;
        this.createdAt = LocalDateTime.now();
    }

    public Long getVoteId() {
        return voteId;
    }

    public Long getSuggestionId() {
        return suggestionId;
    }

    public Long getResidentId() {
        return residentId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}

package com.skrrt.sktas.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "suggestions")
public class Suggestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "suggestion_id")
    private Long suggestionId;

    @Column(name = "resident_id", nullable = false)
    private Long residentId;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private SuggestionStatus status;

    @Column(name = "rejection_reason", length = 500)
    private String rejectionReason;

    @Column(name = "reviewed_by")
    private Long reviewedBy;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "reviewed_at")
    private LocalDateTime reviewedAt;

    protected Suggestion() {
    }

    public Suggestion(
            Long residentId,
            String title,
            String description) {

        this.residentId = residentId;
        this.title = title;
        this.description = description;
        this.status = SuggestionStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public void review(
            SuggestionStatus status,
            Long reviewedBy,
            String rejectionReason) {

        if (this.status != SuggestionStatus.PENDING) {
            throw new IllegalStateException(
                    "Suggestion has already been reviewed"
            );
        }

        if (status != SuggestionStatus.APPROVED &&
                status != SuggestionStatus.REJECTED) {

            throw new IllegalArgumentException(
                    "Invalid review status"
            );
        }

        this.status = status;
        this.reviewedBy = reviewedBy;
        this.rejectionReason =
                status == SuggestionStatus.REJECTED
                        ? rejectionReason
                        : null;

        this.reviewedAt = LocalDateTime.now();
    }

    public Long getSuggestionId() {
        return suggestionId;
    }

    public Long getResidentId() {
        return residentId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public SuggestionStatus getStatus() {
        return status;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public Long getReviewedBy() {
        return reviewedBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getReviewedAt() {
        return reviewedAt;
    }
}

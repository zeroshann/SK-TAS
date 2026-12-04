package com.skrrt.sktas.dto;

public record FeedbackSummary(

        Long projectId,
        Long feedbackCount,
        Double averageRating

) {
}

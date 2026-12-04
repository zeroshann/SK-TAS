package com.skrrt.sktas.dto;

import java.time.LocalDateTime;

public record FeedbackResponse(

        Long feedbackId,
        Long projectId,
        int rating,
        String comment,
        LocalDateTime createdAt

) {
}

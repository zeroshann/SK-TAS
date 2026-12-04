package com.skrrt.sktas.dto;

import com.skrrt.sktas.model.SuggestionStatus;
import java.time.LocalDateTime;

public record SuggestionResponse(

        Long suggestionId,
        String title,
        String description,
        SuggestionStatus status,
        String rejectionReason,
        LocalDateTime createdAt,
        LocalDateTime reviewedAt

) {
}

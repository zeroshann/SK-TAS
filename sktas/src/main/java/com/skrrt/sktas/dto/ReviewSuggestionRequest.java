package com.skrrt.sktas.dto;

import com.skrrt.sktas.model.SuggestionStatus;

public record ReviewSuggestionRequest(

        SuggestionStatus status,
        String rejectionReason

) {
}

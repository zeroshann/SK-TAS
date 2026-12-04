package com.skrrt.sktas.dto;

public record SuggestionVoteResponse(

        Long suggestionId,
        long voteCount,
        boolean voted

) {
}

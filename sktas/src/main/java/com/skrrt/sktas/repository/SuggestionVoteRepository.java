package com.skrrt.sktas.repository;

import com.skrrt.sktas.model.SuggestionVote;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SuggestionVoteRepository
        extends JpaRepository<SuggestionVote, Long> {

    boolean existsBySuggestionIdAndResidentId(
            Long suggestionId,
            Long residentId
    );

    long countBySuggestionId(Long suggestionId);
}

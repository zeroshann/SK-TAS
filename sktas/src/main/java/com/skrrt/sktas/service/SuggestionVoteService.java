package com.skrrt.sktas.service;

import com.skrrt.sktas.model.Suggestion;
import com.skrrt.sktas.model.SuggestionStatus;
import com.skrrt.sktas.model.SuggestionVote;

import com.skrrt.sktas.dto.SuggestionVoteResponse;

import com.skrrt.sktas.repository.SuggestionRepository;
import com.skrrt.sktas.repository.SuggestionVoteRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SuggestionVoteService {

    private final SuggestionRepository suggestionRepository;
    private final SuggestionVoteRepository voteRepository;

    public SuggestionVoteService(
            SuggestionRepository suggestionRepository,
            SuggestionVoteRepository voteRepository) {

        this.suggestionRepository = suggestionRepository;
        this.voteRepository = voteRepository;
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public SuggestionVoteResponse castVote(
            Long suggestionId,
            Long residentId) {

        Suggestion suggestion = suggestionRepository
                .findByIdForUpdate(suggestionId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Suggestion not found"
                        )
                );

        validateApproved(suggestion);

        if (voteRepository
                .existsBySuggestionIdAndResidentId(
                        suggestionId,
                        residentId)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "You have already voted on this suggestion"
            );
        }

        SuggestionVote vote = new SuggestionVote(
                suggestionId,
                residentId
        );

        voteRepository.saveAndFlush(vote);

        long voteCount =
                voteRepository.countBySuggestionId(
                        suggestionId);

        return new SuggestionVoteResponse(
                suggestionId,
                voteCount,
                true
        );
    }

    @Transactional(readOnly = true)
    public long getVoteCount(Long suggestionId) {

        findApprovedSuggestion(suggestionId);

        return voteRepository.countBySuggestionId(
                suggestionId);
    }

    @Transactional(readOnly = true)
    public SuggestionVoteResponse getMyVote(
            Long suggestionId,
            Long residentId) {

        findApprovedSuggestion(suggestionId);

        boolean voted = voteRepository
                .existsBySuggestionIdAndResidentId(
                        suggestionId,
                        residentId);

        long voteCount =
                voteRepository.countBySuggestionId(
                        suggestionId);

        return new SuggestionVoteResponse(
                suggestionId,
                voteCount,
                voted
        );
    }

    private Suggestion findApprovedSuggestion(
            Long suggestionId) {

        Suggestion suggestion = suggestionRepository
                .findById(suggestionId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Suggestion not found"
                        )
                );

        validateApproved(suggestion);

        return suggestion;
    }

    private void validateApproved(Suggestion suggestion) {

        if (suggestion.getStatus()
                != SuggestionStatus.APPROVED) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Approved suggestion not found"
            );
        }
    }
}

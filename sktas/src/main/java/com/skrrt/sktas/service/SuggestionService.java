package com.skrrt.sktas.service;

import com.skrrt.sktas.model.Suggestion;
import com.skrrt.sktas.model.SuggestionStatus;
import com.skrrt.sktas.dto.CreateSuggestionRequest;
import com.skrrt.sktas.dto.ReviewSuggestionRequest;
import com.skrrt.sktas.dto.SuggestionResponse;
import com.skrrt.sktas.repository.SuggestionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SuggestionService {

    private final SuggestionRepository suggestionRepository;

    public SuggestionService(
            SuggestionRepository suggestionRepository) {

        this.suggestionRepository = suggestionRepository;
    }

    @Transactional
    public SuggestionResponse createSuggestion(
            Long residentId,
            CreateSuggestionRequest request) {

        if (request == null ||
                request.title() == null ||
                request.title().isBlank() ||
                request.title().strip().length() > 150 ||
                request.description() == null ||
                request.description().isBlank() ||
                request.description().strip().length() > 2000) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid suggestion information"
            );
        }

        Suggestion suggestion = new Suggestion(
                residentId,
                request.title().strip(),
                request.description().strip()
        );

        return toResponse(
                suggestionRepository.save(suggestion)
        );
    }

    @Transactional(readOnly = true)
    public List<SuggestionResponse> getApprovedSuggestions() {

        return suggestionRepository
                .findByStatusOrderBySuggestionIdDesc(
                        SuggestionStatus.APPROVED)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SuggestionResponse> getMySuggestions(
            Long residentId) {

        return suggestionRepository
                .findByResidentIdOrderBySuggestionIdDesc(
                        residentId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<SuggestionResponse> getAllSuggestions() {

        return suggestionRepository
                .findAllByOrderBySuggestionIdDesc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public SuggestionResponse reviewSuggestion(
            Long suggestionId,
            Long reviewerId,
            ReviewSuggestionRequest request) {

        if (request == null ||
                request.status() == null ||
                request.status() == SuggestionStatus.PENDING) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Review must approve or reject the suggestion"
            );
        }

        String rejectionReason = null;

        if (request.status() == SuggestionStatus.REJECTED) {

            if (request.rejectionReason() == null ||
                    request.rejectionReason().isBlank() ||
                    request.rejectionReason().strip().length()
                            > 500) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "A valid rejection reason is required"
                );
            }

            rejectionReason =
                    request.rejectionReason().strip();
        }

        Suggestion suggestion = suggestionRepository
                .findByIdForUpdate(suggestionId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Suggestion not found"
                        )
                );

        if (suggestion.getStatus()
                != SuggestionStatus.PENDING) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Suggestion has already been reviewed"
            );
        }

        suggestion.review(
                request.status(),
                reviewerId,
                rejectionReason
        );

        return toResponse(
                suggestionRepository.save(suggestion)
        );
    }

    private SuggestionResponse toResponse(
            Suggestion suggestion) {

        return new SuggestionResponse(
                suggestion.getSuggestionId(),
                suggestion.getTitle(),
                suggestion.getDescription(),
                suggestion.getStatus(),
                suggestion.getRejectionReason(),
                suggestion.getCreatedAt(),
                suggestion.getReviewedAt()
        );
    }
}

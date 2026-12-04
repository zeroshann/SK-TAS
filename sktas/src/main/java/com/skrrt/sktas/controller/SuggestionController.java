package com.skrrt.sktas.controller;

import com.skrrt.sktas.dto.CreateSuggestionRequest;
import com.skrrt.sktas.dto.ReviewSuggestionRequest;
import com.skrrt.sktas.dto.SuggestionResponse;
import com.skrrt.sktas.service.SuggestionService;
import com.skrrt.sktas.security.SktasUserDetails;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/suggestions")
public class SuggestionController {

    private final SuggestionService suggestionService;

    public SuggestionController(
            SuggestionService suggestionService) {

        this.suggestionService = suggestionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SuggestionResponse createSuggestion(
            @RequestBody CreateSuggestionRequest request,
            @AuthenticationPrincipal
                    SktasUserDetails principal) {

        return suggestionService.createSuggestion(
                principal.getUserId(),
                request
        );
    }

    @GetMapping
    public List<SuggestionResponse> getApprovedSuggestions() {

        return suggestionService.getApprovedSuggestions();
    }

    @GetMapping("/mine")
    public List<SuggestionResponse> getMySuggestions(
            @AuthenticationPrincipal
                    SktasUserDetails principal) {

        return suggestionService.getMySuggestions(
                principal.getUserId()
        );
    }

    @GetMapping("/review")
    public List<SuggestionResponse> getAllSuggestions() {

        return suggestionService.getAllSuggestions();
    }

    @PatchMapping("/{id}/review")
    public SuggestionResponse reviewSuggestion(
            @PathVariable Long id,
            @RequestBody ReviewSuggestionRequest request,
            @AuthenticationPrincipal
                    SktasUserDetails principal) {

        return suggestionService.reviewSuggestion(
                id,
                principal.getUserId(),
                request
        );
    }
}

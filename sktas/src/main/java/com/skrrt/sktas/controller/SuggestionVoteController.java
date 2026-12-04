package com.skrrt.sktas.controller;

import com.skrrt.sktas.dto.SuggestionVoteResponse;
import com.skrrt.sktas.service.SuggestionVoteService;
import com.skrrt.sktas.security.SktasUserDetails;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.http.HttpStatus;

import java.util.Map;

@RestController
@RequestMapping("/api/suggestions")
public class SuggestionVoteController {

    private final SuggestionVoteService voteService;

    public SuggestionVoteController(
            SuggestionVoteService voteService) {

        this.voteService = voteService;
    }

    @PostMapping("/{id}/votes")
    @ResponseStatus(HttpStatus.CREATED)
    public SuggestionVoteResponse castVote(
            @PathVariable Long id,
            @AuthenticationPrincipal
                    SktasUserDetails principal) {

        return voteService.castVote(
                id,
                principal.getUserId()
        );
    }

    @GetMapping("/{id}/votes")
    public Map<String, Long> getVoteCount(
            @PathVariable Long id) {

        return Map.of(
                "suggestionId", id,
                "voteCount", voteService.getVoteCount(id)
        );
    }

    @GetMapping("/{id}/votes/me")
    public SuggestionVoteResponse getMyVote(
            @PathVariable Long id,
            @AuthenticationPrincipal
                    SktasUserDetails principal) {

        return voteService.getMyVote(
                id,
                principal.getUserId()
        );
    }
}

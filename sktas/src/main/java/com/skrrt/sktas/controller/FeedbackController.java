package com.skrrt.sktas.controller;

import com.skrrt.sktas.dto.FeedbackRequest;
import com.skrrt.sktas.dto.FeedbackResponse;
import com.skrrt.sktas.dto.FeedbackSummary;

import com.skrrt.sktas.service.FeedbackService;
import com.skrrt.sktas.security.SktasUserDetails;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(
            FeedbackService feedbackService) {

        this.feedbackService = feedbackService;
    }

    @PostMapping("/project/{projectId}")
    @ResponseStatus(HttpStatus.CREATED)
    public FeedbackResponse submitFeedback(
            @PathVariable Long projectId,
            @RequestBody FeedbackRequest request,
            @AuthenticationPrincipal
                    SktasUserDetails principal) {

        return feedbackService.submitFeedback(
                projectId,
                principal.getUserId(),
                request
        );
    }

    @GetMapping("/project/{projectId}/summary")
    public FeedbackSummary getSummary(
            @PathVariable Long projectId) {

        return feedbackService.getSummary(projectId);
    }

    @GetMapping("/project/{projectId}/me")
    public FeedbackResponse getMyFeedback(
            @PathVariable Long projectId,
            @AuthenticationPrincipal
                    SktasUserDetails principal) {

        return feedbackService.getMyFeedback(
                projectId,
                principal.getUserId()
        );
    }

    @GetMapping("/project/{projectId}")
    public List<FeedbackResponse> getProjectFeedback(
            @PathVariable Long projectId) {

        return feedbackService.getProjectFeedback(
                projectId
        );
    }
}

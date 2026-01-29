package com.solveria.ai.api.controller;

import com.solveria.ai.api.request.CompleteRequest;
import com.solveria.ai.api.response.CompleteResponse;
import com.solveria.ai.application.port.in.CompletePromptUseCase;
import com.solveria.ai.domain.model.Completion;
import com.solveria.ai.domain.model.Prompt;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for prompt completion.
 */
@RestController
@RequestMapping("/api/v1/ai")
public class CompleteController {

    private final CompletePromptUseCase completeUseCase;

    public CompleteController(CompletePromptUseCase completeUseCase) {
        this.completeUseCase = completeUseCase;
    }

    @PostMapping("/complete")
    public ResponseEntity<CompleteResponse> complete(@Valid @RequestBody CompleteRequest request) {
        var prompt = Prompt.of(request.prompt());
        Completion c = completeUseCase.complete(prompt);
        return ResponseEntity.ok(new CompleteResponse(c.content(), c.model(), c.tokensUsed()));
    }
}

package com.blindbook.blindbook.controller;

import com.blindbook.blindbook.dto.PromptResponseDTO;
import com.blindbook.blindbook.model.PromptResponse;
import com.blindbook.blindbook.service.PromptResponseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prompts/{promptId}/responses")
public class PromptResponseController {

    private final PromptResponseService promptResponseService;

    public PromptResponseController(PromptResponseService promptResponseService) {
        this.promptResponseService = promptResponseService;
    }

    // pozovi create
    @PostMapping
    public PromptResponse createPromptResponse(@PathVariable String promptId, @RequestBody PromptResponse request) {
        return promptResponseService.createPromptResponse(
                promptId,
                request.getBoardId(),
                request.getText(),
                request.getBookName(),
                request.getImageUrl(),
                request.getNote()
        );
    }

    // pozovi delete
    @DeleteMapping("/{promptResponseId}")
    public void deletePromptResponse(@PathVariable String promptResponseId) {
        promptResponseService.deletePromptResponse(promptResponseId);
    }

    @GetMapping
    public List<PromptResponseDTO> getPromptResponses(@PathVariable String promptId) {
        return promptResponseService.getPromptResponses(promptId);
    }
}

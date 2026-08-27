package com.blindbook.blindbook.controller;

import com.blindbook.blindbook.dto.PromptCardDTO;
import com.blindbook.blindbook.model.Prompt;
import com.blindbook.blindbook.service.PromptService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/boards/{boardId}/prompts")
public class PromptController {

    private final PromptService promptService;

    public PromptController(PromptService promptService) {
        this.promptService = promptService;
    }

    @PostMapping
    public Prompt createPrompt(
            @PathVariable String boardId,
            @RequestBody Prompt request
    ) {
        return promptService.createPrompt(
                boardId,
                request.getText(),
                request.getImageUrl(),
                request.getNote()
        );
    }

    @DeleteMapping("/{promptId}")
    public void deletePrompt(@PathVariable String promptId) {
        promptService.deletePrompt(promptId);
    }

    @GetMapping
    public List<PromptCardDTO> getPrompts(@PathVariable String boardId) {
        return promptService.getBoardPrompts(boardId);
    }
}

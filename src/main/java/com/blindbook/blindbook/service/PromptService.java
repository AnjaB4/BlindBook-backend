package com.blindbook.blindbook.service;

import com.blindbook.blindbook.dto.PromptCardDTO;
import com.blindbook.blindbook.model.AppUser;
import com.blindbook.blindbook.model.Prompt;
import com.blindbook.blindbook.repository.PromptRepository;
import com.blindbook.blindbook.repository.PromptResponseRepository;
import com.blindbook.blindbook.repository.UserRepository;
import com.blindbook.blindbook.security.CurrentUserService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PromptService {

    private final PromptRepository promptRepository;
    private final CurrentUserService currentUserService;
    private final PromptResponseRepository promptResponseRepository;
    private final UserRepository userRepository;

    public PromptService(PromptRepository promptRepository, CurrentUserService currentUserService, PromptResponseRepository promptResponseRepository, UserRepository userRepository) {
        this.promptRepository = promptRepository;
        this.currentUserService = currentUserService;
        this.promptResponseRepository = promptResponseRepository;
        this.userRepository = userRepository;
    }

    // CREATE
    public Prompt createPrompt(String boardId, String text, String imageUrl, String note) {

        AppUser user = currentUserService.getCurrentUser();

        Prompt prompt = new Prompt();
        prompt.setBoardId(boardId);
        prompt.setCreatedByUserId(user.getId());
        prompt.setText(text);
        prompt.setImageUrl(imageUrl);
        prompt.setNote(note);
        prompt.setCreatedAt(LocalDateTime.now());

        return promptRepository.save(prompt);

    }

    // DELETE
    public void deletePrompt(String promptId) {
        Prompt prompt = promptRepository.findById(promptId)
                .orElseThrow(() -> new RuntimeException("Prompt not found"));

        promptResponseRepository.deleteByPromptId(promptId);
        promptRepository.delete(prompt);
    }


    // GET ALL
    public List<PromptCardDTO> getBoardPrompts(String boardId) {

        List<Prompt> prompts = promptRepository.findByBoardId(boardId);
        List<PromptCardDTO> result = new ArrayList<>();

        for (Prompt prompt: prompts) {
            long responseCount = promptResponseRepository.countByPromptId(prompt.getId());

            AppUser author = userRepository.findById(prompt.getCreatedByUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            PromptCardDTO dto = new PromptCardDTO(
                    prompt.getId(),
                    prompt.getBoardId(),
                    prompt.getCreatedByUserId(),
                    author.getUsername(),
                    prompt.getText(),
                    prompt.getNote(),
                    prompt.getImageUrl(),
                    prompt.getCreatedAt(),
                    responseCount
            );

            result.add(dto);
        }

        return result;
    }

//    public List<Prompt> getBoardPrompts(String boardId) {
//        return promptRepository.findByBoardId(boardId);
//    }
}

package com.blindbook.blindbook.service;

import com.blindbook.blindbook.dto.PromptResponseDTO;
import com.blindbook.blindbook.model.AppUser;
import com.blindbook.blindbook.model.PromptResponse;
import com.blindbook.blindbook.repository.PromptResponseRepository;
import com.blindbook.blindbook.repository.UserRepository;
import com.blindbook.blindbook.security.CurrentUserService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PromptResponseService {

    private final PromptResponseRepository responseRepository;
    private final CurrentUserService currentUserService;
    private final UserRepository userRepository;


    public PromptResponseService(PromptResponseRepository responseRepository, CurrentUserService currentUserService, UserRepository userRepository) {
        this.responseRepository = responseRepository;
        this.currentUserService = currentUserService;
        this.userRepository = userRepository;
    }

    // CRETE
    public PromptResponse createPromptResponse(String promptId,
                                         String boardId,
                                         String text,
                                         String bookName,
                                         String imageUrl,
                                         String note) {
        AppUser user = currentUserService.getCurrentUser();

        PromptResponse promptResponse = new PromptResponse();
        promptResponse.setPromptId(promptId);
        promptResponse.setBoardId(boardId);
        promptResponse.setCreatedByUserId(user.getId());
        promptResponse.setText(text);
        promptResponse.setBookName(bookName);
        promptResponse.setImageUrl(imageUrl);
        promptResponse.setNote(note);
        promptResponse.setCreatedAt(LocalDateTime.now());

        return responseRepository.save(promptResponse);
    }

    // DELETE
    public void deletePromptResponse(String promptResponseId) {

        PromptResponse promptResponse = responseRepository.findById(promptResponseId)
                .orElseThrow(() -> new RuntimeException("Prompt response not found"));

        responseRepository.delete(promptResponse);
    }


    // GET ALL
    public List<PromptResponseDTO> getPromptResponses(String promptId) {

        List<PromptResponse> promptResponses = responseRepository.findByPromptId(promptId);

        List<PromptResponseDTO> result = new ArrayList<>();

        for (PromptResponse promptResponse : promptResponses) {
            AppUser author = userRepository.findById(promptResponse.getCreatedByUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            PromptResponseDTO dto = new PromptResponseDTO(
                    promptResponse.getId(),
                    promptResponse.getPromptId(),
                    promptResponse.getBoardId(),
                    promptResponse.getCreatedByUserId(),
                    author.getUsername(),
                    promptResponse.getText(),
                    promptResponse.getBookName(),
                    promptResponse.getImageUrl(),
                    promptResponse.getNote(),
                    promptResponse.getCreatedAt()
            );

            result.add(dto);
        }

        return result;
    }
}

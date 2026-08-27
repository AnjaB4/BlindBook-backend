package com.blindbook.blindbook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class PromptResponseDTO {

    private String id;
    private String promptId;
    private String boardId;

    private String createdByUserId;
    private String createdByUsername;

    private String text;
    private String bookName;
    private String imageUrl;
    private String note;

    private LocalDateTime createdAt;
}

package com.blindbook.blindbook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class PromptCardDTO {

    private String id;
    private String boardId;
    private String createdByUserId;
    private String createdByUsername;

    private String text;
    private String note;
    private String imageUrl;

    private LocalDateTime createdAt;
    private long responseCount;
}

package com.blindbook.blindbook.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@Document(collection = "responses")
public class PromptResponse {

    @Id
    private String id;

    private String promptId;
    private String boardId;

    private String createdByUserId;

    private String text;
    private String bookName;
    private String imageUrl;
    private String note;

    private LocalDateTime createdAt;
}

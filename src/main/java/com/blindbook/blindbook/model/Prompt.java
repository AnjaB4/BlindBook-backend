package com.blindbook.blindbook.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@Document(collection = "prompts")
public class Prompt {

    @Id
    private String id;

    private String boardId;
    private String createdByUserId;

    private String text; //prompt text
    private String imageUrl; //book cover, optional
    private String note; //optional

    private LocalDateTime createdAt;
}

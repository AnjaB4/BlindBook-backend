package com.blindbook.blindbook.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@Document(collection = "boards")
public class Board {

    @Id
    private String id;

    private String user1Id;
    private String user2Id;

    private LocalDateTime createdAt;

    public Board() {}

    public Board(String user1Id, String user2Id) {
        this.user1Id = user1Id;
        this.user2Id = user2Id;
        this.createdAt = LocalDateTime.now();
    }

}

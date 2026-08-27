package com.blindbook.blindbook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class BoardResponseDTO {

    private String id;
    private String otherUserId;
    private String otherUsername;
    private LocalDateTime createdAt;
}

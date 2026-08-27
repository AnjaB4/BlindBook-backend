package com.blindbook.blindbook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserResponseDTO {

    private String id;
    private String username;
    private String email;
}

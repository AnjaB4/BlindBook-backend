package com.blindbook.blindbook.dto;

import lombok.Data;

@Data
public class RegisterUserDTO {

    //public RegisterUserDTO() {}

    private String username;
    private String email;
    private String password;

}

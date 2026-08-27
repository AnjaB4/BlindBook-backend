package com.blindbook.blindbook.controller;

import com.blindbook.blindbook.dto.LoginResponseDTO;
import com.blindbook.blindbook.dto.RegisterUserDTO;
import com.blindbook.blindbook.dto.LoginUserDTO;
import com.blindbook.blindbook.dto.UserResponseDTO;
import com.blindbook.blindbook.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {

        this.userService = userService;
    }

    @PostMapping("/register")
    public UserResponseDTO register(@RequestBody RegisterUserDTO dto) {

        return userService.register(dto);
    }

    @PostMapping("login")
    public LoginResponseDTO login(@RequestBody LoginUserDTO dto) {

        return userService.login(dto);
    }
}

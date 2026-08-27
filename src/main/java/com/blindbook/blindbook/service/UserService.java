package com.blindbook.blindbook.service;

import com.blindbook.blindbook.dto.LoginResponseDTO;
import com.blindbook.blindbook.dto.LoginUserDTO;
import com.blindbook.blindbook.dto.RegisterUserDTO;
import com.blindbook.blindbook.dto.UserResponseDTO;
import com.blindbook.blindbook.model.AppUser;
import com.blindbook.blindbook.repository.UserRepository;
import com.blindbook.blindbook.security.JwtService;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UserResponseDTO register(RegisterUserDTO dto) {

        if (userRepository.findByEmail(dto.getEmail()) != null) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already exists"
            );
        }

        AppUser user = new AppUser(
                dto.getUsername(),
                dto.getEmail(),
                passwordEncoder.encode(dto.getPassword())
        );

        AppUser saved = userRepository.save(user);

        return new UserResponseDTO(
                saved.getId(),
                saved.getUsername(),
                saved.getEmail()
        );
    }

    public LoginResponseDTO login(@NonNull LoginUserDTO dto) {

        AppUser user = userRepository.findByEmail(dto.getEmail());

        if (user == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
            );
        }

        // matches uzima obicnu lozinku(dto) izracuna hash i uporedi sa hashom iz baze
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Wrong password"
            );
        }

        String token = jwtService.generateToken(user.getEmail());

        UserResponseDTO userDTO = new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail()
        );

        return new LoginResponseDTO(token, userDTO);
    }
}

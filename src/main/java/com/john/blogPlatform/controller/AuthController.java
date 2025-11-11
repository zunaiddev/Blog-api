package com.john.blogPlatform.controller;

import com.john.blogPlatform.domain.dto.AuthResponse;
import com.john.blogPlatform.domain.dto.LoginRequest;
import com.john.blogPlatform.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        UserDetails details = authService.authenticate(
                request.getEmail(),
                request.getPassword()
        );

        String token = authService.generateToken(details);

        return AuthResponse.builder()
                .token(token)
                .expiresIn(86400)
                .build();
    }
}

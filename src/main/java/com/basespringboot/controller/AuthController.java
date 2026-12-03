package com.basespringboot.controller;

import java.util.Locale;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.basespringboot.dto.LoginDto;
import com.basespringboot.dto.RegisterDto;
import com.basespringboot.entity.User;
import com.basespringboot.repository.UserRepository;
import com.basespringboot.security.JwtService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> register(
            @Valid @RequestBody RegisterDto dto) {

        String email = dto.getEmail()
            .trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmail(email)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email deja utilise"
            );
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(
            passwordEncoder.encode(dto.getPassword())
        );

        User saved = userRepository.save(user);

        return Map.of(
            "id", saved.getId(),
            "email", saved.getEmail()
        );
    }

    @PostMapping("/login")
    public Map<String, String> login(
            @Valid @RequestBody LoginDto dto) {

        String email = dto.getEmail()
            .trim().toLowerCase(Locale.ROOT);

        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Identifiants incorrects"
            ));

        if (!passwordEncoder.matches(
                dto.getPassword(), user.getPassword())) {

            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Identifiants incorrects"
            );
        }

        String token = jwtService.generateToken(user);

        return Map.of(
            "token", token,
            "tokenType", "Bearer"
        );
    }

    @GetMapping("/me")
    public Map<String, String> me(
            @AuthenticationPrincipal Jwt jwt) {

        return Map.of("email", jwt.getSubject());
    }
}
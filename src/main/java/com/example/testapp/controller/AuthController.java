package com.example.testapp.controller;

import com.example.testapp.dto.AuthResponse;
import com.example.testapp.dto.LoginRequest;
import com.example.testapp.entity.User;
import com.example.testapp.repository.UserRepository;
import com.example.testapp.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.
        AuthenticationManager;
import org.springframework.security.authentication.
        UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.
        PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository repository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;

    @PostMapping("/register")
    public String register(@RequestBody User user) {

        user.setPassword(
                encoder.encode(user.getPassword()));

        repository.save(user);

        return "User Registered";
    }

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()));

        String token =
                jwtUtil.generateToken(
                        request.getUsername());

        return new AuthResponse(token);
    }
}

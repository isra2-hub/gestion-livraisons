package com.fsb.projet1.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.fsb.projet1.dto.requestes.LoginRequest;
import com.fsb.projet1.dto.requestes.RegisterRequest;
import com.fsb.projet1.entity.User;
import com.fsb.projet1.services.JwtService;
import com.fsb.projet1.services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(
            UserService userService,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    // =========================
    // REGISTER
    // =========================

    @PostMapping("/register")
    public ResponseEntity<User> register(
            @RequestBody @Valid RegisterRequest registerRequest) {

        User user = userService.Register(registerRequest);

        return ResponseEntity.ok(user);
    }

    // =========================
    // LOGIN
    // =========================

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody @Valid LoginRequest request) {

        // 1. Vérifier email + password
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()
                        )
                );

        // 2. Si les identifiants sont corrects,
        // on crée un JWT pour cet utilisateur
        String token =
                jwtService.generateToken(request.getEmail());

        // 3. Retourner le JWT au client
        return ResponseEntity.ok(token);
    }
}
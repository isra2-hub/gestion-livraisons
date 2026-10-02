package com.fsb.projet1.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import com.fsb.projet1.dto.requestes.ForgotPasswordRequest;
import com.fsb.projet1.dto.requestes.LoginRequest;
import com.fsb.projet1.dto.requestes.RegisterRequest;
import com.fsb.projet1.dto.requestes.ResetPasswordRequest;
import com.fsb.projet1.entity.Role;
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
    // CREATE ADMIN
    // =========================



    // =========================
    // REGISTER USER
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
    authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                    request.getEmail(),
                    request.getPassword()
            )
    );

    // 2. Récupérer l'utilisateur
    User user = userService.getByEmail(
            request.getEmail()
    );

    // 3. Vérifier le rôle
    if (request.getRole() != null &&
            !request.getRole().equals(user.getRole().name())) {

        return ResponseEntity
                .status(403)
                .body("Ce compte n'est pas autorisé pour ce type de connexion.");
    }

    // 4. Générer le JWT
    String token = jwtService.generateAccessToken(
            request.getEmail(),
            user.getRole().name()
    );

    // 5. Retourner le token
    return ResponseEntity.ok(token);
}
    // =========================
    // FORGOT PASSWORD
    // =========================

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(
            @RequestBody ForgotPasswordRequest request) {

        userService.forgotPassword(
                request.getEmail()
        );

        return ResponseEntity.ok(
                "Si cet email existe, un lien de réinitialisation sera envoyé."
        );
    }

    // =========================
    // RESET PASSWORD
    // =========================

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(
            @RequestBody ResetPasswordRequest request) {

        userService.resetPassword(
                request.getToken(),
                request.getNewPassword()
        );

        return ResponseEntity.ok(
                "Mot de passe réinitialisé avec succès"
        );
    }
}


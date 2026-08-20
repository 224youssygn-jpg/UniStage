package com.unistage.controller;

import com.unistage.dto.*;
import com.unistage.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register/etudiant")
    public ResponseEntity<Map<String, String>> registerEtudiant(@Valid @RequestBody RegisterEtudiantRequest request) {
        String response = authService.registerEtudiant(request);
        return new ResponseEntity<>(Map.of("message", response), HttpStatus.CREATED);
    }

    @PostMapping("/register/entreprise")
    public ResponseEntity<Map<String, String>> registerEntreprise(@Valid @RequestBody RegisterEntrepriseRequest request) {
        String response = authService.registerEntreprise(request);
        return new ResponseEntity<>(Map.of("message", response), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        AuthResponse authResponse = authService.login(request);
        return ResponseEntity.ok(authResponse);
    }
}

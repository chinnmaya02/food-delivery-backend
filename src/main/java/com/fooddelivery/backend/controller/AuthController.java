package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.dto.LoginRequest;
import com.fooddelivery.backend.dto.SignupRequest;
import com.fooddelivery.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@Valid @RequestBody SignupRequest req) {
        authService.signup(req, false);
        return ResponseEntity.ok().body("user registered");
    }

    // quick way to create an admin account
    @PostMapping("/signup-admin")
    public ResponseEntity<?> signupAdmin(@Valid @RequestBody SignupRequest req) {
        authService.signup(req, true);
        return ResponseEntity.ok().body("admin registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
        authService.login(req);
        // For now we just return a message. (Later we can add JWT.)
        return ResponseEntity.ok().body("login ok");
    }
}

package com.fooddelivery.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/utils/bcrypt")
public class UtilsController {
    private final PasswordEncoder encoder;
    public UtilsController(PasswordEncoder encoder) { this.encoder = encoder; }

    @PostMapping("/hash")
    public Map<String, String> hash(@RequestBody Map<String, String> body) {
        String plain = body.getOrDefault("plain", "");
        return Map.of("hash", encoder.encode(plain));
    }

    @PostMapping("/check")
    public Map<String, Boolean> check(@RequestBody Map<String, String> body) {
        String plain = body.getOrDefault("plain", "");
        String hash  = body.getOrDefault("hash", "");
        return Map.of("matches", encoder.matches(plain, hash));
    }
}

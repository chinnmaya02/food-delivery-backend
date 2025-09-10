package com.fooddelivery.backend.service;

import com.fooddelivery.backend.dto.LoginRequest;
import com.fooddelivery.backend.dto.SignupRequest;
import com.fooddelivery.backend.entity.Role;
import com.fooddelivery.backend.entity.User;
import com.fooddelivery.backend.repo.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;

    public AuthService(UserRepository repo, PasswordEncoder encoder, AuthenticationManager authManager) {
        this.repo = repo; this.encoder = encoder; this.authManager = authManager;
    }

    public void signup(SignupRequest req, boolean asAdmin) {
        if (repo.existsByEmail(req.email())) throw new IllegalArgumentException("Email already used");
        User u = User.builder()
                .name(req.name())
                .email(req.email())
                .password(encoder.encode(req.password()))
                .role(asAdmin ? Role.ADMIN : Role.USER)
                .build();
        repo.save(u);
    }

    public void login(LoginRequest req) {
        // will throw if invalid
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));
    }
}

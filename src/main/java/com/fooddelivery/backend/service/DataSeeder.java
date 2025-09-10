package com.fooddelivery.backend.service;

import com.fooddelivery.backend.dto.SignupRequest;
import com.fooddelivery.backend.repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {
    private final AuthService auth;
    private final UserRepository repo;

    public DataSeeder(AuthService auth, UserRepository repo) {
        this.auth = auth; this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() == 0) {
            auth.signup(new SignupRequest("Admin", "admin@fd.com", "admin123"), true);
        }
    }
}

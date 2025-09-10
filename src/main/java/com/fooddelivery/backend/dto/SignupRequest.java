package com.fooddelivery.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SignupRequest(
        @NotBlank String name,
        @Email String email,
        @Size(min = 6, message = "password must be >= 6 characters")
        String password
) {}

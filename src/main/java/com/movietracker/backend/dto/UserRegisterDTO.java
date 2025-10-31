package com.movietracker.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRegisterDTO(
        @NotBlank String name,
        @Email String email,
        @NotBlank String password
) {}

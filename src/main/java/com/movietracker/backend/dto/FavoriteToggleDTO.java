package com.movietracker.backend.dto;

import jakarta.validation.constraints.NotNull;

public record FavoriteToggleDTO(

        @NotNull
        Long userId,

        @NotNull
        Long movieId
) {}
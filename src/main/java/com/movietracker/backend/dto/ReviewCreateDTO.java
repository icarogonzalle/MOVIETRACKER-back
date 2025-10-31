package com.movietracker.backend.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ReviewCreateDTO(
        @NotNull
        Long userId,

        @NotNull
        Long movieId,

        @NotNull
        @Min(0)
        @Max(10)
        Integer rating,

        String comment
) {

}

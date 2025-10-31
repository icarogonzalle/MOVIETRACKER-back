package com.movietracker.backend.dto;

import java.util.Set;

public record UserDTO(

        Long id,

        String name,

        String email,

        Set<String> favoriteMovies,

        Set<String> favoriteActors,

        Set<String> favoriteDirectors
) {}
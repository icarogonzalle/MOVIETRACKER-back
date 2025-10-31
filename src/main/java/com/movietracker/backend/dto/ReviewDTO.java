package com.movietracker.backend.dto;

public record ReviewDTO(

        Long id,

        String comment,

        Integer rating,

        Long userId,

        Long movieId
) {

}

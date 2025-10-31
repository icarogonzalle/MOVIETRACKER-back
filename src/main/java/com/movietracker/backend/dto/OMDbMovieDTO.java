package com.movietracker.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class OMDbMovieDTO {
    @JsonProperty("Title") private String title;
    @JsonProperty("Year") private String year;
    @JsonProperty("Genre") private String genre;
    @JsonProperty("Director") private String director;
    @JsonProperty("Actors") private String actors;
    @JsonProperty("Poster") private String poster;
    @JsonProperty("imdbID") private String imdbId;
    @JsonProperty("imdbRating") private String imdbRating;
}
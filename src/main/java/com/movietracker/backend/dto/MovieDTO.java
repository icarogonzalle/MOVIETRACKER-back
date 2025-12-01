package com.movietracker.backend.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
public class MovieDTO {

        public Long id;
        public String title;
        public Integer year;
        public String genre;
        public String poster;
        public String omdbId;
        public String imdbRating;
        public String directorName;
        public Set<String> actors;


}


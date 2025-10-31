package com.movietracker.backend.service;

import com.movietracker.backend.dto.OMDbMovieDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "omdbClient", url = "https://www.omdbapi.com")
public interface OMDbClientFeign {

    @GetMapping
    OMDbMovieDTO getMovieByTitle(
            @RequestParam("t") String title,
            @RequestParam("apikey") String apiKey
    );
}

package com.movietracker.backend.controller;

import com.movietracker.backend.dto.MovieDTO;
import com.movietracker.backend.service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movietracker/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public List<MovieDTO> list(@RequestParam(required = false) String q) {
        return movieService.list(q);
    }


    @GetMapping("/{id}")
    public MovieDTO get(@PathVariable Long id) {
        return movieService.get(id);
    }

    /**
     * busca filme no banco ou OMDb se não existir
     */
    @GetMapping("/fetch")
    public MovieDTO findOrFetch(@RequestParam String title) {
        return movieService.findOrFetchMovie(title);
    }
}

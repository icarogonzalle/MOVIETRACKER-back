package com.movietracker.backend.controller;

import com.movietracker.backend.dto.ReviewCreateDTO;
import com.movietracker.backend.dto.ReviewDTO;
import com.movietracker.backend.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/movietracker/reviews")
public class ReviewController {
    private final ReviewService service;
    public ReviewController(ReviewService service) { this.service =
            service; }
    @GetMapping("/movie/{movieId}")
    public List<ReviewDTO> listByMovie(@PathVariable Long movieId) {
        return service.listByMovie(movieId);
    }
    @PostMapping
    public ReviewDTO create(@Valid @RequestBody ReviewCreateDTO payload) {
        return service.create(payload);
    }
}
package com.movietracker.backend.service;

import com.movietracker.backend.dto.ReviewCreateDTO;
import com.movietracker.backend.dto.ReviewDTO;
import com.movietracker.backend.entity.Movie;
import com.movietracker.backend.entity.Review;
import com.movietracker.backend.entity.User;
import com.movietracker.backend.exception.ResourceNotFoundException;
import com.movietracker.backend.repository.MovieRepository;
import com.movietracker.backend.repository.ReviewRepository;
import com.movietracker.backend.repository.UserRepository;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;


@Service
public class ReviewService {
    private final ReviewRepository reviewRepo;
    private final UserRepository userRepo;
    private final MovieRepository movieRepo;


    public ReviewService(ReviewRepository reviewRepo, UserRepository userRepo, MovieRepository movieRepo) {
        this.reviewRepo = reviewRepo;
        this.userRepo = userRepo;
        this.movieRepo = movieRepo;
    }


    public List<ReviewDTO> listByMovie(Long movieId) {
        return reviewRepo.findByMovieId(movieId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }


    public ReviewDTO create(ReviewCreateDTO dto) {
        User u = userRepo.findById(dto.userId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + dto.userId()));
        Movie m = movieRepo.findById(dto.movieId())
                .orElseThrow(() -> new ResourceNotFoundException("Filme não encontrado: " + dto.movieId()));


        Review r = new Review();
        r.setUser(u);
        r.setMovie(m);
        r.setRating(dto.rating());
        r.setComment(dto.comment());


        r = reviewRepo.save(r);
        return toDTO(r);
    }


    private ReviewDTO toDTO(Review r) {
        return new ReviewDTO(
                r.getId(),
                r.getComment(),
                r.getRating(),
                r.getUser().getId(),
                r.getMovie().getId()
        );
    }
}

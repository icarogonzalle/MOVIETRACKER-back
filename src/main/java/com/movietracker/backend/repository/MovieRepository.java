package com.movietracker.backend.repository;

import com.movietracker.backend.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    // Busca um filme pelo identificador externo da OMDb
    Optional<Movie> findByOmdbId(String omdbId);

    // Busca por título
    List<Movie> findByTitleContainingIgnoreCase(String title);
}

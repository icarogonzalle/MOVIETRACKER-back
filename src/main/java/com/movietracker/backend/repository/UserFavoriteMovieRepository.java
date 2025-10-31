package com.movietracker.backend.repository;

import com.movietracker.backend.entity.UserFavoriteMovie;
import com.movietracker.backend.entity.UserFavoriteMovieId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserFavoriteMovieRepository extends JpaRepository<UserFavoriteMovie, UserFavoriteMovieId> {
}
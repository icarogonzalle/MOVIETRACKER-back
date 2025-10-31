package com.movietracker.backend.repository;

import com.movietracker.backend.entity.Director;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DirectorRepository extends JpaRepository<Director, Long> {

    // Buscar por nome (para evitar duplicação)
    Optional<Director> findByName(String name);
}

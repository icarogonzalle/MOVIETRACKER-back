package com.movietracker.backend.repository;

import com.movietracker.backend.entity.Actor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {

    // Buscar por nome (para evitar duplicação)
    Optional<Actor> findByName(String name);
}


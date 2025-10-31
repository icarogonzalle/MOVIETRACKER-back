package com.movietracker.backend.repository;

import com.movietracker.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    //bsca por email
    Optional<User> findByEmail(String email);

    // verifica se existe um usuário com o mesmo email
    boolean existsByEmail(String email);
}

package com.movietracker.backend.controller;

import com.movietracker.backend.dto.FavoriteToggleDTO;
import com.movietracker.backend.dto.UserDTO;
import com.movietracker.backend.dto.UserLoginDTO;
import com.movietracker.backend.dto.UserRegisterDTO;
import com.movietracker.backend.entity.Movie;
import com.movietracker.backend.entity.User;
import com.movietracker.backend.exception.ResourceNotFoundException;
import com.movietracker.backend.repository.MovieRepository;
import com.movietracker.backend.repository.UserRepository;
import com.movietracker.backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/movietracker/users")
public class UserController {

    private final UserService userService;
    private final UserRepository userRepo;
    private final MovieRepository movieRepo;


    public UserController(UserService userService, UserRepository userRepo,
                          MovieRepository movieRepo) {
        this.userService = userService;
        this.userRepo = userRepo;
        this.movieRepo = movieRepo;
    }

    @GetMapping("/{id}")
    public UserDTO get(@PathVariable Long id) {

        return userService.get(id);
    }

    @GetMapping
    public List<UserDTO> getAll() {
        return userService.getAll();
    }

    // Adicionar/Remover favorito (toggle) – simples para MVP
    @PostMapping("/favorites/movies/toggle")
    @Transactional
    public UserDTO toggleFavoriteMovie(@Valid @RequestBody FavoriteToggleDTO
                                               dto) {
        User u = userRepo.findById(dto.userId())
                .orElseThrow(()-> new ResourceNotFoundException("User not found: " + dto.userId()));
        Movie m = movieRepo.findById(dto.movieId())
                .orElseThrow(()-> new ResourceNotFoundException("Movie not found: " + dto.movieId()));
        if (u.getFavoriteMovies().contains(m)) {
            u.getFavoriteMovies().remove(m);
        } else {
            u.getFavoriteMovies().add(m);
        }
        userRepo.save(u);
        return userService.get(u.getId());
    }

    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@Valid @RequestBody UserRegisterDTO dto) {
        UserDTO newUser = userService.register(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }

    @PostMapping("/login")
    public ResponseEntity<UserDTO> login(@Valid @RequestBody UserLoginDTO dto) {
        UserDTO user = userService.login(dto);
        return ResponseEntity.ok(user);
    }
}
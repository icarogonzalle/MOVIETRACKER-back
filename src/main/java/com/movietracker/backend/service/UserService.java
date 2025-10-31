package com.movietracker.backend.service;



import com.movietracker.backend.dto.UserDTO;
import com.movietracker.backend.dto.UserLoginDTO;
import com.movietracker.backend.dto.UserRegisterDTO;
import com.movietracker.backend.entity.Actor;
import com.movietracker.backend.entity.Director;
import com.movietracker.backend.entity.Movie;
import com.movietracker.backend.entity.User;
import com.movietracker.backend.exception.ResourceNotFoundException;
import com.movietracker.backend.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,  PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    public UserDTO get(Long id) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado " + id));


        return new UserDTO(
                u.getId(),
                u.getName(),
                u.getEmail(),
                u.getFavoriteMovies().stream().map(Movie::getTitle).collect(Collectors.toSet()),
                u.getFavoriteActors().stream().map(Actor::getName).collect(Collectors.toSet()),
                u.getFavoriteDirectors().stream().map(Director::getName).collect(Collectors.toSet())
        );
    }

    public List<UserDTO> getAll() {
        List<User> users = userRepository.findAll();

        return users.stream()
                .map(u -> new UserDTO(
                        u.getId(),
                        u.getName(),
                        u.getEmail(),
                        u.getFavoriteMovies().stream().map(Movie::getTitle).collect(Collectors.toSet()),
                        u.getFavoriteActors().stream().map(Actor::getName).collect(Collectors.toSet()),
                        u.getFavoriteDirectors().stream().map(Director::getName).collect(Collectors.toSet())
                ))
                .collect(Collectors.toList());
    }

    public UserDTO register(UserRegisterDTO dto) {
        if (userRepository.existsByEmail(dto.email())) {
            throw new IllegalArgumentException("Email já cadastrado");
        }

        User u = new User();
        u.setName(dto.name());
        u.setEmail(dto.email());
        u.setPassword(passwordEncoder.encode(dto.password()));

        userRepository.save(u);

        return new UserDTO(u.getId(), u.getName(), u.getEmail(), Set.of(), Set.of(), Set.of());
    }

    public UserDTO login(UserLoginDTO dto) {
        User u = userRepository.findByEmail(dto.email())
                .orElseThrow(() -> new ResourceNotFoundException("Email ou senha invalido(s)"));

        if (!passwordEncoder.matches(dto.password(), u.getPassword())) {
            throw new IllegalArgumentException("Email ou senha invalido(s)");
        }

        return new UserDTO(
                u.getId(),
                u.getName(),
                u.getEmail(),
                u.getFavoriteMovies().stream().map(Movie::getTitle).collect(Collectors.toSet()),
                u.getFavoriteActors().stream().map(Actor::getName).collect(Collectors.toSet()),
                u.getFavoriteDirectors().stream().map(Director::getName).collect(Collectors.toSet())
        );
    }
}

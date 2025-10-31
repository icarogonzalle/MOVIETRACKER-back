package com.movietracker.backend.service;


import com.movietracker.backend.dto.ActorDTO;
import com.movietracker.backend.entity.Actor;
import com.movietracker.backend.exception.ResourceNotFoundException;
import com.movietracker.backend.repository.ActorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ActorService {
    private final ActorRepository repo;

    public ActorService(ActorRepository repo) {
        this.repo = repo;
    }

    public List<ActorDTO> list() {
        return repo.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ActorDTO get(Long id) {
        Actor a = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ator não encontrado: " + id));
        return toDTO(a);
    }

    private ActorDTO toDTO(Actor a) {
        return new ActorDTO(
                a.getId(),
                a.getName(),
                a.getNationality()
        );
    }
}

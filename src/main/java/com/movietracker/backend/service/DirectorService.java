package com.movietracker.backend.service;


import com.movietracker.backend.dto.DirectorDTO;
import com.movietracker.backend.entity.Director;
import com.movietracker.backend.exception.ResourceNotFoundException;
import com.movietracker.backend.repository.DirectorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DirectorService {
    private final DirectorRepository repo;

    public DirectorService(DirectorRepository repo) {
        this.repo = repo;
    }

    public List<DirectorDTO> list() {
        return repo.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public DirectorDTO get(Long id) {
        Director d = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Diretor não encontrado: " + id));
        return toDTO(d);
    }

    private DirectorDTO toDTO(Director d) {
        return new DirectorDTO(
                d.getId(),
                d.getName(),
                d.getNationality()
        );
    }
}

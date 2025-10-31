package com.movietracker.backend.controller;

import com.movietracker.backend.dto.DirectorDTO;
import com.movietracker.backend.entity.Director;
import com.movietracker.backend.service.DirectorService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/movietracker/directors")
public class DirectorController {
    private final DirectorService service;

    public DirectorController(DirectorService service) {
        this.service = service;
    }

    @GetMapping
    public List<DirectorDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public DirectorDTO get(@PathVariable Long id) {
        return service.get(id);
    }
}

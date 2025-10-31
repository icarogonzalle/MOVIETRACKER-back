package com.movietracker.backend.controller;

import com.movietracker.backend.dto.ActorDTO;
import com.movietracker.backend.entity.Actor;
import com.movietracker.backend.service.ActorService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/movietracker/actors")
public class ActorController {
    private final ActorService service;

    public ActorController(ActorService service) {
        this.service = service;
    }

    @GetMapping
    public List<ActorDTO> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public ActorDTO get(@PathVariable Long id) {
        return service.get(id);
    }
}

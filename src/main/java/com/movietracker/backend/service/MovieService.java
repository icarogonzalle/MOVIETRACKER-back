package com.movietracker.backend.service;

import com.movietracker.backend.dto.MovieDTO;
import com.movietracker.backend.dto.OMDbMovieDTO;
import com.movietracker.backend.entity.Actor;
import com.movietracker.backend.entity.Movie;
import com.movietracker.backend.exception.ResourceNotFoundException;
import com.movietracker.backend.repository.MovieRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final OMDbClientFeign omdbClient;

    @Value("${omdb.api.key}")
    private String apiKey;

    public MovieService(MovieRepository movieRepository, OMDbClientFeign omdbClient) {
        this.movieRepository = movieRepository;
        this.omdbClient = omdbClient;
    }

    /**
     * Lista todos os filmes do banco ou filtra por título.
     */
    public List<MovieDTO> list(String q) {
        log.info("Listando filmes. Parâmetro de busca: {}", q);

        // 1. Sem filtro -> lista tudo do banco
        if (q == null || q.isBlank()) {
            List<Movie> all = movieRepository.findAll();
            return all.stream()
                    .map(this::toDTO)
                    .collect(Collectors.toList());
        }

        // 2. Com filtro -> tenta achar no banco
        List<Movie> movies = movieRepository.findByTitleContainingIgnoreCase(q);

        if (!movies.isEmpty()) {
            return movies.stream()
                    .map(this::toDTO)
                    .collect(Collectors.toList());
        }

        // 3. Não achou no banco -> tenta buscar na OMDb
        log.info("Nenhum filme encontrado no banco para '{}'. Consultando OMDb...", q);

        try {
            MovieDTO fetched = findOrFetchMovie(q); // esse cara já salva no banco
            return List.of(fetched);
        } catch (ResourceNotFoundException e) {
            log.warn("Filme '{}' não encontrado nem no banco nem na OMDb", q);
            return List.of(); // front continua vendo lista vazia
        }
    }

    /**
     * Busca um filme específico por ID.
     */
    public MovieDTO get(Long id) {
        log.info("Buscando filme por ID: {}", id);
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Filme não encontrado: " + id));
        return toDTO(movie);
    }

    /**
     * Busca filme no banco; se não existir, consulta a OMDb API e salva.
     */
    public MovieDTO findOrFetchMovie(String title) {
        log.info("Buscando filme '{}'", title);

        // 1. Tenta encontrar no banco
        Movie movie = movieRepository.findByTitleContainingIgnoreCase(title).stream()
                .findFirst()
                .orElseGet(() -> {
                    log.info("Filme '{}' não encontrado no banco. Consultando OMDb...", title);

                    // 2. Consulta OMDb API via Feign
                    OMDbMovieDTO dto = omdbClient.getMovieByTitle(title, apiKey);

                    if (dto == null || dto.getTitle() == null) {
                        log.warn("OMDb não retornou resultados para '{}'", title);
                        throw new ResourceNotFoundException("Filme não encontrado na OMDb: " + title);
                    }

                    // 3. Cria a entidade Movie
                    Movie newMovie = new Movie();
                    newMovie.setTitle(dto.getTitle());
                    newMovie.setYear(parseYear(dto.getYear()));
                    newMovie.setGenre(dto.getGenre());
                    newMovie.setPoster(dto.getPoster());
                    newMovie.setOmdbId(dto.getImdbId());
                    newMovie.setImdbRating(dto.getImdbRating());

                    // 4. Salva no banco
                    Movie saved = movieRepository.save(newMovie);
                    log.info("Filme '{}' salvo com sucesso (ID: {})", saved.getTitle(), saved.getId());
                    return saved;
                });

        // 5. Converte para DTO antes de retornar
        return toDTO(movie);
    }

    /**
     * Converte entidade para DTO.
     */
    private MovieDTO toDTO(Movie m) {
        Set<String> actorNames = m.getActors().stream()
                .map(Actor::getName)
                .collect(Collectors.toSet());

        return new MovieDTO(
                m.getId(),
                m.getTitle(),
                m.getYear(),
                m.getGenre(),
                m.getPoster(),
                m.getOmdbId(),
                m.getImdbRating(),
                (m.getDirector() != null ? m.getDirector().getName() : null),
                actorNames
        );
    }

    /**
     * Faz parsing do ano (a OMDb devolve como string).
     */
    private Integer parseYear(String yearStr) {
        try {
            return (yearStr != null && !yearStr.isBlank())
                    ? Integer.parseInt(yearStr.replaceAll("[^0-9]", ""))
                    : null;
        } catch (NumberFormatException e) {
            log.warn("Erro ao converter ano '{}'", yearStr);
            return null;
        }
    }
}

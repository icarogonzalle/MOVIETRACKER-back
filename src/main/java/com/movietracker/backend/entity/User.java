package com.movietracker.backend.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "`user`") // user é palavra reservada em alguns bancos; usa crase no MySQL
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=100)
    private String name;

    @Column(nullable=false, unique=true, length=100)
    private String email;

    @Column(nullable=false, length=255)
    private String password;

    // favoritos: filmes (tabela user_favorite_movies)
    @ManyToMany
    @JoinTable(
            name = "user_favorite_movies",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "movie_id")
    )
    private Set<Movie> favoriteMovies = new HashSet<>();

    // favoritos: atores (tabela user_favorite_actors)
    @ManyToMany
    @JoinTable(
            name = "user_favorite_actors",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    private Set<Actor> favoriteActors = new HashSet<>();

    // favoritos: diretores (tabela user_favorite_directors)
    @ManyToMany
    @JoinTable(
            name = "user_favorite_directors",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "director_id")
    )
    private Set<Director> favoriteDirectors = new HashSet<>();

    // getters setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<Movie> getFavoriteMovies() {
        return favoriteMovies;
    }

    public void setFavoriteMovies(Set<Movie> favoriteMovies) {
        this.favoriteMovies = favoriteMovies;
    }

    public Set<Actor> getFavoriteActors() {
        return favoriteActors;
    }

    public void setFavoriteActors(Set<Actor> favoriteActors) {
        this.favoriteActors = favoriteActors;
    }

    public Set<Director> getFavoriteDirectors() {
        return favoriteDirectors;
    }

    public void setFavoriteDirectors(Set<Director> favoriteDirectors) {
        this.favoriteDirectors = favoriteDirectors;
    }
}

package com.movietracker.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "movie_actor")
public class MovieActor {

    @EmbeddedId
    private MovieActorId id;

    @ManyToOne
    @MapsId("movieId")
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @ManyToOne
    @MapsId("actorId")
    @JoinColumn(name = "actor_id")
    private Actor actor;

    // Campo extra opcional — se quiser guardar o papel do ator no filme
    // private String roleName;


    // get e set


    public MovieActorId getId() {
        return id;
    }

    public void setId(MovieActorId id) {
        this.id = id;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Actor getActor() {
        return actor;
    }

    public void setActor(Actor actor) {
        this.actor = actor;
    }

    // Caso queira incluir o campo roleName no futuro:
    // public String getRoleName() {
    //     return roleName;
    // }
    //
    // public void setRoleName(String roleName) {
    //     this.roleName = roleName;
    // }
}

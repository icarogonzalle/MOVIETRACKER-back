package com.movietracker.backend.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class MovieActorId implements Serializable {
    @Column(name="movie_id")
    private Long movieId;

    @Column(name="actor_id")
    private Long actorId;

    public MovieActorId() {

    }

    public MovieActorId(Long movieId, Long actorId) {
        this.movieId = movieId; this.actorId = actorId;
    }


    // getters/setters
    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public Long getActorId() {
        return actorId;
    }

    public void setActorId(Long actorId) {
        this.actorId = actorId;
    }

    // equals & hashCode
    @Override public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof MovieActorId)) return false;
        MovieActorId that = (MovieActorId) o;
        return Objects.equals(movieId, that.movieId) &&
                Objects.equals(actorId, that.actorId);
    }

    @Override public int hashCode(){
        return Objects.hash(movieId, actorId);
    }


}

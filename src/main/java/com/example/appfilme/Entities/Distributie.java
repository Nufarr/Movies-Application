/** Clasa pentru Distributie - ca entitate
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "distributie")
public class Distributie {

    @EmbeddedId
    private DistributiePK id;

    @ManyToOne
    @MapsId("idFilm")
    @JsonIgnore
    @JoinColumn(name = "id_film")
    private Film film;

    @ManyToOne
    @MapsId("idActor")
    @JsonIgnore
    @JoinColumn(name = "id_actor")
    private Actor actor;

    public Distributie() {}
    public Distributie(Film film, Actor actor) {
        this.film = film;
        this.actor = actor;
    }

    public DistributiePK getId() {
        return id;
    }
    public void setId(DistributiePK id) {
        this.id = id;
    }
    public Film getFilm() {
        return film;
    }
    public void setFilm(Film film) {
        this.film = film;
    }
    public Actor getActor() {
        return actor;
    }
    public void setActor(Actor actor) {
        this.actor = actor;
    }
}

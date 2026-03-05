/** Clasa pentru GenFilm - tabela de legatura intre genuuri si filme - ca entitate
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "genfilm")
public class GenFilm {

    @EmbeddedId
    private GenFilmPK id;

    @ManyToOne
    @MapsId("idFilm")
    @JsonIgnore
    @JoinColumn(name = "id_film")
    private Film film;

    @ManyToOne
    @MapsId("idGen")
    @JsonIgnore
    @JoinColumn(name = "id_gen")
    private Gen gen;

    // Getters and Setters
    public GenFilmPK getId() {
        return id;
    }

    public void setId(GenFilmPK id) {
        this.id = id;
    }
    public GenFilm() {}

    public Film getFilm() {
        return film;
    }
    public void setFilm(Film film) {
        this.film = film;
    }
    public Gen getGen() {
        return gen;
    }
    public void setGen(Gen gen) {
        this.gen = gen;
    }
}


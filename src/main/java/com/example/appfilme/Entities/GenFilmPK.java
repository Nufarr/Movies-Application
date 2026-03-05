/** Clasa pentru GenFilm - cheie primara cu Embaddable
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class GenFilmPK implements Serializable {

    @Column(name = "id_film")
    private Integer idFilm;

    @Column(name = "id_gen")
    private Integer idGen;

    // Default constructor
    public GenFilmPK() {}

    // Constructor with fields
    public GenFilmPK(Integer idFilm, Integer idGen) {
        this.idFilm = idFilm;
        this.idGen = idGen;
    }

    // Getters and Setters
    public Integer getIdFilm() {
        return idFilm;
    }

    public void setIdFilm(Integer idFilm) {
        this.idFilm = idFilm;
    }

    public Integer getIdGen() {
        return idGen;
    }

    public void setIdGen(Integer idGen) {
        this.idGen = idGen;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        GenFilmPK that = (GenFilmPK) obj;
        return Objects.equals(idFilm, that.idFilm) && Objects.equals(idGen, that.idGen);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idFilm, idGen);
    }
}

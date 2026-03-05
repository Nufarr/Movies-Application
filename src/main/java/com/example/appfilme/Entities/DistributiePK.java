/** Clasa pentru Distributie - cheie primara cu Embaddable
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class DistributiePK implements Serializable {

    @Column(name = "id_film")
    private Integer idFilm;

    @Column(name = "id_actor")
    private Integer idActor;

    public DistributiePK() {}

    public DistributiePK(Integer idFilm, Integer idActor) {
        this.idFilm = idFilm;
        this.idActor = idActor;
    }

    public Integer getIdFilm() {
        return idFilm;
    }
    public void setIdFilm(Integer idFilm) {
        this.idFilm = idFilm;
    }
    public Integer getIdActor() {
        return idActor;
    }
    public void setIdActor(Integer idActor) {
        this.idActor = idActor;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        DistributiePK that = (DistributiePK) obj;
        return Objects.equals(idFilm, that.idFilm) && Objects.equals(idActor, that.idActor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idFilm, idActor);
    }
}

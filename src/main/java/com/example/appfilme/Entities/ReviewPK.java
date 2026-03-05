/** Clasa pentru Review-uri - cheie primara cu Embaddable
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ReviewPK implements Serializable {
    @Column(name = "id_film")
    private Integer idFilm;

    @Column(name = "id_utilizator")
    private Integer idUser;

    public ReviewPK() {}
    public ReviewPK(Integer idFilm, Integer idUser) {
        this.idFilm = idFilm;
        this.idUser = idUser;
    }
    public Integer getIdFilm() {
        return idFilm;
    }
    public void setIdFilm(Integer idFilm) {
        this.idFilm = idFilm;
    }
    public Integer getIdUser() {
        return idUser;
    }
    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ReviewPK that = (ReviewPK) obj;
        return Objects.equals(idFilm, that.idFilm) && Objects.equals(idUser, that.idUser);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idFilm, idUser);
    }
}

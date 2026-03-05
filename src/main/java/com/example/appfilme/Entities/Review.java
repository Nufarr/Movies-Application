/** Clasa pentru Review - ca entitate
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "review")
public class Review {

    @EmbeddedId
    private ReviewPK id;

    @ManyToOne
    @MapsId("idFilm")
    @JsonIgnore
    @JoinColumn(name = "id_film")
    private Film film;

    @ManyToOne
    @MapsId("idUser")
    @JsonIgnore
    @JoinColumn(name = "id_utilizator")
    private User user;

    @Column(name = "descriere")
    private String descriere;

    @Column(name = "scor")
    private double scor;

    public Review() {}
    public Review(String descriere, double scor) {
        this.descriere = descriere;
        this.scor = scor;
    }
    public ReviewPK getId() {
        return id;
    }
    public void setId(ReviewPK id) {
        this.id = id;
    }
    public String getDescriere() {
        return descriere;
    }
    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }
    public double getScor() {
        return scor;
    }
    public void setScor(double scor) {
        this.scor = scor;
    }
    public void setFilm(Film film) {
        this.film = film;
    }
    public Film getFilm() {
        return film;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
}

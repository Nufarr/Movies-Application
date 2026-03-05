/** Clasa pentru Filme - ca entitate
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "film")
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idFilm;

    @Column(name = "denumire")
    private String title;

    @Column(name = "data_aparitie")
    private LocalDate releaseDate;

    @Column(name = "rating")
    private double rating;

    @Column(name = "buget")
    private Integer budget;

    @Column(name = "descriere")
    private String description;

//    @ManyToMany
//    Set<Gen> genuri;

    @OneToMany(mappedBy = "film")
    @JsonIgnore
    private List<GenFilm> FilmGens = new ArrayList<>();

    @OneToMany(mappedBy = "film")
    @JsonIgnore
    private List<Distributie> distributieFilm = new ArrayList<>();

    @OneToMany(mappedBy = "film")
    @JsonIgnore
    private List<Review> reviewFilm = new ArrayList<>();

    @ManyToOne
    @JsonManagedReference
    @JoinColumn(name = "id_director")
    private Director director;


    // Getters and Setters
    public Integer getIdFilm() {
        return idFilm;
    }

    public void setIdFilm(Integer idFilm) {
        this.idFilm = idFilm;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public Integer getBudget() {
        return budget;
    }

    public void setBudget(Integer budget) {
        this.budget = budget;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Director getDirector() {
        return director;
    }

    public void setDirector(Director director) {
        this.director = director;
    }

    public List<GenFilm> getFilmGens() {
        return FilmGens;
    }
    public void setFilmGens(List<GenFilm> filmGens) {
        FilmGens = filmGens;
    }

    public List<Distributie> getDistributie() {
        return distributieFilm;
    }

    public void setDistributie(List<Distributie> distributie) {
        this.distributieFilm = distributie;
    }

    public List<Review> getReviewFilm() {
        return reviewFilm;
    }
    public void setReviewFilm(List<Review> reviewFilm) {
        this.reviewFilm = reviewFilm;
    }
}


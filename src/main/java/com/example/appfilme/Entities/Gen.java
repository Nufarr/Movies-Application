/** Clasa pentru Genuri - ca entitate
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "gen")
public class Gen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idGen;

    @Column(name = "denumire")
    private String denumire;

//    @ManyToMany
//    Set<Film> filme;

    @OneToMany(mappedBy = "gen")
    @JsonIgnore
    private List<GenFilm> genFilms = new ArrayList<>();

    // Getters and Setters
    public Integer getIdGen() {
        return idGen;
    }

    public void setIdGen(Integer idGen) {
        this.idGen = idGen;
    }

    public String getDenumire() {
        return denumire;
    }

    public void setDenumire(String denumire) {
        this.denumire = denumire;
    }

    public List<GenFilm> getGenFilms() {
        return genFilms;
    }
    public void setGenFilms(List<GenFilm> genFilms) {
        this.genFilms = genFilms;
    }
}

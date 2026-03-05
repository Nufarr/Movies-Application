/** Clasa pentru Director - ca entitate
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "director")
public class Director {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idDirector;

    @Column(name = "nume")
    private String lastName;

    @Column(name = "prenume")
    private String firstName;

    @Column(name = "data_nasterii")
    private LocalDate birthDate;

    @Column(name = "sex")
    private char gender;

    @Column(name = "nationalitate")
    private String nationality;

    @OneToMany(mappedBy = "director")
    @JsonBackReference
    private List<Film> films;

    // Getters and Setters

    public Director() {}

    public Integer getIdDirector() {
        return idDirector;
    }
    public void setIdDirector(Integer idDirector) {
        this.idDirector = idDirector;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public LocalDate getBirthDate() {
        return birthDate;
    }
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
    public char getGender() {
        return gender;
    }
    public void setGender(char gender) {
        this.gender = gender;
    }
    public String getNationality() {
        return nationality;
    }
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public List<Film> getFilms() {
        return films;
    }

    public void setFilms(List<Film> films) {
        this.films = films;
    }
}


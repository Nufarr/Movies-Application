/** Clasa pentru Actori - ca entitate
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "actor")
public class Actor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idActor;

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

    @OneToMany(mappedBy = "actor")
    @JsonIgnore
    private List<Distributie> distributie = new ArrayList<>();

    // Getters and Setters
    public Integer getIdActor() {
        return idActor;
    }
    public void setIdActor(Integer idActor) {
        this.idActor = idActor;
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

    public List<Distributie> getDistributie() {
        return distributie;
    }

    public void setDistributie(List<Distributie> distributie) {
        this.distributie = distributie;
    }
}

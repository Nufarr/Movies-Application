/** Test pentru Entity-ul de Director
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entity;

import com.example.appfilme.Entities.Director;
import com.example.appfilme.Entities.Film;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DirectorTest {

    private Director director;

    @BeforeEach
    public void setUp() {
        director = new Director();
    }

    // Test 1: Setarea si obtinerea ID-ului
    @Test
    public void testSetAndGetIdDirector() {
        director.setIdDirector(1);
        assertEquals(1, director.getIdDirector());
    }

    // Test 2: Setarea si obtinerea numelui
    @Test
    public void testSetAndGetLastName() {
        director.setLastName("Nolan");
        assertEquals("Nolan", director.getLastName());
    }

    // Test 3: Setarea si obtinerea prenumelui
    @Test
    public void testSetAndGetFirstName() {
        director.setFirstName("Christopher");
        assertEquals("Christopher", director.getFirstName());
    }

    // Test 4: Setarea si obtinerea datei de nastere
    @Test
    public void testSetAndGetBirthDate() {
        LocalDate birthDate = LocalDate.of(1970, 7, 30);
        director.setBirthDate(birthDate);
        assertEquals(birthDate, director.getBirthDate());
    }

    // Test 5: Setarea si obtinerea sexului
    @Test
    public void testSetAndGetGender() {
        director.setGender('M');
        assertEquals('M', director.getGender());
    }

    // Test 6: Setarea si obtinerea nationalitatii
    @Test
    public void testSetAndGetNationality() {
        director.setNationality("British");
        assertEquals("British", director.getNationality());
    }

    // Test 7: Setarea si obtinerea listei de filme
    @Test
    public void testSetAndGetFilms() {
        Film film = new Film();
        film.setTitle("Inception");
        List<Film> films = new ArrayList<>();
        films.add(film);

        director.setFilms(films);
        assertEquals(1, director.getFilms().size());
        assertEquals("Inception", director.getFilms().get(0).getTitle());
    }

    // Test 8: Initializarea colectiei implicite
    @Test
    public void testDefaultCollectionInitialization() {
        assertNull(director.getFilms());
    }

    // Test 9: Adaugarea in mod direct a unui film in lista
    @Test
    public void testAddElementToFilmsList() {
        List<Film> films = new ArrayList<>();
        director.setFilms(films);

        Film film = new Film();
        film.setTitle("Tenet");
        director.getFilms().add(film);

        assertEquals(1, director.getFilms().size());
        assertEquals("Tenet", director.getFilms().get(0).getTitle());
    }
}


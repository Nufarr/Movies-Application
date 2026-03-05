/** Test pentru Entity-ul de Filme
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entity;

import com.example.appfilme.Entities.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class FilmTest {

    private Film film;

    @BeforeEach
    public void setUp() {
        film = new Film();
    }

    // Test 1: Setarea si obtinerea ID-ului
    @Test
    public void testSetAndGetIdFilm() {
        film.setIdFilm(1);
        assertEquals(1, film.getIdFilm());
    }

    // Test 2: Setarea si obtinerea titlului
    @Test
    public void testSetAndGetTitle() {
        film.setTitle("Inception");
        assertEquals("Inception", film.getTitle());
    }

    // Test 3: Setarea si obtinerea datei in care a iesit in cinema
    @Test
    public void testSetAndGetReleaseDate() {
        LocalDate releaseDate = LocalDate.of(2010, 7, 16);
        film.setReleaseDate(releaseDate);
        assertEquals(releaseDate, film.getReleaseDate());
    }

    // Test 4: Setarea si obtinerea rating-ului
    @Test
    public void testSetAndGetRating() {
        film.setRating(9.0);
        assertEquals(9.0, film.getRating());
    }

    // Test 5: Setarea si obtinerea bugetului
    @Test
    public void testSetAndGetBudget() {
        film.setBudget(160000000);
        assertEquals(160000000, film.getBudget());
    }

    // Test 6: Setarea si obtinerea descrierii
    @Test
    public void testSetAndGetDescription() {
        film.setDescription("A mind-bending thriller");
        assertEquals("A mind-bending thriller", film.getDescription());
    }

    // Test 7: Setarea si obtinerea regizorului
    @Test
    public void testSetAndGetDirector() {
        Director director = new Director();
        director.setLastName("Nolan");
        film.setDirector(director);

        assertEquals("Nolan", film.getDirector().getLastName());
    }

    // Test 8: Setarea si obtinerea genurilor (FilmGens)
    @Test
    public void testSetAndGetFilmGens() {
        GenFilm genFilm = new GenFilm();
        List<GenFilm> genres = new ArrayList<>();
        genres.add(genFilm);

        film.setFilmGens(genres);
        assertEquals(1, film.getFilmGens().size());
    }

    // Test 9: Setarea si obtinerea distributiei de actori (Distributie)
    @Test
    public void testSetAndGetDistributie() {
        Distributie actor = new Distributie();
        List<Distributie> actors = new ArrayList<>();
        actors.add(actor);

        film.setDistributie(actors);
        assertEquals(1, film.getDistributie().size());
    }

    // Test 10: Setarea si obtinerea recenziilor
    @Test
    public void testSetAndGetReviews() {
        Review review = new Review();
        List<Review> reviews = new ArrayList<>();
        reviews.add(review);

        film.setReviewFilm(reviews);
        assertEquals(1, film.getReviewFilm().size());
    }

    // Test 11: Verificarea valorilor implicite
    @Test
    public void testDefaultCollectionInitialization() {
        assertNotNull(film.getFilmGens());
        assertNotNull(film.getDistributie());
        assertNotNull(film.getReviewFilm());
        assertTrue(film.getFilmGens().isEmpty());
        assertTrue(film.getDistributie().isEmpty());
        assertTrue(film.getReviewFilm().isEmpty());
    }
}


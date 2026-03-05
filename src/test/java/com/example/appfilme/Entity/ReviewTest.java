/** Test pentru Entity-ul de Review
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entity;

import com.example.appfilme.Entities.Film;
import com.example.appfilme.Entities.Review;
import com.example.appfilme.Entities.ReviewPK;
import com.example.appfilme.Entities.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ReviewTest {

    private Review review;
    private ReviewPK reviewPK;
    private Film film;
    private User user;

    @BeforeEach
    public void setUp() {
        review = new Review();
        reviewPK = new ReviewPK();
        film = new Film();
        user = new User();

        film.setIdFilm(1);
        user.setIdUser(2);
        reviewPK.setIdFilm(1);
        reviewPK.setIdUser(2);
    }

    // Test 1: Testarea constructor-ului implicit
    @Test
    public void testDefaultConstructor() {
        Review emptyReview = new Review();
        assertNull(emptyReview.getDescriere());
        assertEquals(0.0, emptyReview.getScor());
    }

    // Test 2: Testarea constructor-ului cu parametrii
    @Test
    public void testParameterizedConstructor() {
        Review review = new Review("Great movie", 9.5);
        assertEquals("Great movie", review.getDescriere());
        assertEquals(9.5, review.getScor());
    }

    // Test 3: Setarea si obtinerea cheii compuse
    @Test
    public void testSetAndGetId() {
        review.setId(reviewPK);
        assertEquals(reviewPK, review.getId());
    }

    // Test 4: Setarea si obtinerea descrierii
    @Test
    public void testSetAndGetDescriere() {
        review.setDescriere("Excellent storyline");
        assertEquals("Excellent storyline", review.getDescriere());
    }

    // Test 5: Setarea si obtinerea scorului
    @Test
    public void testSetAndGetScor() {
        review.setScor(8.7);
        assertEquals(8.7, review.getScor());
    }

    // Test 6: Setarea si obtinerea filmului
    @Test
    public void testSetAndGetFilm() {
        review.setFilm(film);
        assertEquals(film, review.getFilm());
    }

    // Test 7: Setarea si obtinerea utilizatorului
    @Test
    public void testSetAndGetUser() {
        review.setUser(user);
        assertEquals(user, review.getUser());
    }

    // Test 8: Verificarea relatiei bidirectionale si a cheii compuse
    @Test
    public void testBidirectionalRelationship() {
        review.setFilm(film);
        review.setUser(user);
        review.setId(reviewPK);

        assertEquals(1, review.getId().getIdFilm());
        assertEquals(2, review.getId().getIdUser());
    }

    // Test 9: Valorile implicite pentru campurile neinitializate
    @Test
    public void testDefaultValues() {
        Review newReview = new Review();
        assertNull(newReview.getFilm());
        assertNull(newReview.getUser());
        assertNull(newReview.getId());
        assertEquals(0.0, newReview.getScor());
    }
}


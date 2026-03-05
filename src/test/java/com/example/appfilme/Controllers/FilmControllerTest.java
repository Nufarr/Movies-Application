/** Test pentru Controller-ul de Filme
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;


import com.example.appfilme.Entities.Film;
import com.example.appfilme.Entities.Review;
import com.example.appfilme.Services.FilmService;
import com.example.appfilme.Services.ReviewService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FilmControllerTest {

    @Mock
    private FilmService filmService;

    @Mock
    private ReviewService reviewService;

    @Mock
    private Model model;

    @InjectMocks
    private FilmController filmController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // Test 1: Extragerea cu succes a tuturor filmelor
    @Test
    public void testGetAllFilms() {
        Film film = new Film();
        film.setTitle("Test Film");
        when(filmService.getAllFilmsOrdered("name")).thenReturn(List.of(film));

        String viewName = filmController.getAllFilms("name", model);
        assertEquals("film-list", viewName);
        verify(model).addAttribute(eq("films"), anyList());
    }

    // Test 2: Extragerea tuturor filmelor (caz in care lista de filme este goala)
    @Test
    public void testGetAllFilmsEmpty() {
        when(filmService.getAllFilmsOrdered("name")).thenReturn(List.of());

        String viewName = filmController.getAllFilms("name", model);
        assertEquals("film-list", viewName);
        verify(model).addAttribute(eq("error"), eq("No films available."));
    }

    // Test 3: Extragerea cu succes a tuturor detaliilor pentru un film
    @Test
    public void testGetFilmDetailsSuccess() {
        Film film = new Film();
        film.setIdFilm(1);
        film.setTitle("Test Movie");
        List<String> genres = List.of("Action");
        List<Map<String, Object>> actors = List.of(Map.of("name", "John Doe"));
        Map<String, Object> director = Map.of("name", "Jane Doe");
        List<Review> reviews = List.of(new Review());
        List<String> reviewer = List.of("John");

        when(filmService.getFilmById(1)).thenReturn(film);
        when(filmService.getGenresByFilmId(1)).thenReturn(genres);
        when(filmService.getActorsByFilmId(1)).thenReturn(actors);
        when(filmService.getDirectorsByFilmId(1)).thenReturn(director);
        when(reviewService.getReviewByFilmId(1)).thenReturn(reviews);
        when(reviewService.getNameOfReviewer(1)).thenReturn(reviewer);

        String viewName = filmController.getFilmDetails(1, model);
        assertEquals("film-details", viewName);
        verify(model).addAttribute(eq("film"), any(Film.class));
        verify(model).addAttribute(eq("genres"), anyList());
        verify(model).addAttribute(eq("director"), anyMap());
        verify(model).addAttribute(eq("actors"), anyList());
        verify(model).addAttribute(eq("reviews"), anyList());
    }

    // Test 4: Extragerea tuturor detaliilor pentru un film al carui ID nu exista
    @Test
    public void testGetFilmDetailsNotFound() {
        when(filmService.getFilmById(1)).thenReturn(null);

        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            filmController.getFilmDetails(1, model);
        });

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }

    // Test 5: Extragerea cu succes a unui film dupa ID pentru un apel API
    @Test
    public void testGetFilmByIdApiSuccess() {
        Film film = new Film();
        film.setIdFilm(1);
        film.setTitle("API Movie");

        when(filmService.getFilmById(1)).thenReturn(film);

        Film result = filmController.getFilmByIdApi(1);
        assertNotNull(result);
        assertEquals("API Movie", result.getTitle());
    }

    // Test 6: Extragerea unui film dupa ID pentru un apel API (caz in care filmul nu exista)
    @Test
    public void testGetFilmByIdApiNotFound() {
        when(filmService.getFilmById(1)).thenReturn(null);

        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            filmController.getFilmByIdApi(1);
        });

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }

    // Test 7: Extragerea cu succes a genurilor pentru un film
    @Test
    public void testGetFilmGenresByIdApi() {
        when(filmService.getGenresByFilmId(1)).thenReturn(List.of("Action", "Drama"));

        List<String> genres = filmController.getFilmWithGenresByIdApi(1);
        assertEquals(2, genres.size());
        assertTrue(genres.contains("Action"));
    }

    // Test 8: Extragerea genurilor pentru un film cand acestea nu exista
    @Test
    public void testGetFilmGenresByIdApiNoContent() {
        when(filmService.getGenresByFilmId(1)).thenReturn(List.of());

        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            filmController.getFilmWithGenresByIdApi(1);
        });

        assertEquals(HttpStatus.NO_CONTENT, exception.getStatusCode());
    }
}

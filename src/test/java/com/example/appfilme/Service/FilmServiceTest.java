/** Test pentru Entity-ul de Filme
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Service;

import com.example.appfilme.Entities.Film;
import com.example.appfilme.Repositories.FilmRepository;
import com.example.appfilme.Services.FilmService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FilmServiceTest {

    @Mock
    private FilmRepository filmRepository;

    @InjectMocks
    private FilmService filmService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // Test 1: Extrage cu succes toate filmele
    @Test
    public void testGetAllFilms() {
        Film film = new Film();
        film.setTitle("Inception");
        when(filmRepository.findAllFilms()).thenReturn(List.of(film));

        List<Film> films = filmService.getAllFilms();
        assertEquals(1, films.size());
        assertEquals("Inception", films.get(0).getTitle());
        verify(filmRepository, times(1)).findAllFilms();
    }

    // Test 2: Extrage toate filmele (caz fara rezultat)
    @Test
    public void testGetAllFilmsEmpty() {
        when(filmRepository.findAllFilms()).thenReturn(List.of());

        List<Film> films = filmService.getAllFilms();
        assertTrue(films.isEmpty());
    }

    // Test 3: Extrage cu succes filmul dupa ID
    @Test
    public void testGetFilmByIdSuccess() {
        Film film = new Film();
        film.setIdFilm(1);
        film.setTitle("Interstellar");
        when(filmRepository.findFilmById(1)).thenReturn(film);

        Film result = filmService.getFilmById(1);
        assertNotNull(result);
        assertEquals("Interstellar", result.getTitle());
    }

    // Test 4: Extrage filmul dupa ID (caz in care filmul nu este gasit)
    @Test
    public void testGetFilmByIdNotFound() {
        when(filmRepository.findFilmById(1)).thenReturn(null);

        Film result = filmService.getFilmById(1);
        assertNull(result);
    }

    // Test 5: Extrage genurile filmului dupa ID
    @Test
    public void testGetGenresByFilmId() {
        when(filmRepository.findGenresByFilmId(1)).thenReturn(List.of("Action", "Thriller"));

        List<String> genres = filmService.getGenresByFilmId(1);
        assertEquals(2, genres.size());
        assertTrue(genres.contains("Action"));
    }

    // Test 6: Extrage genurile filmului dupa ID (caz in care genurile nu sunt precizate)
    @Test
    public void testGetGenresByFilmIdEmpty() {
        when(filmRepository.findGenresByFilmId(1)).thenReturn(List.of());

        List<String> genres = filmService.getGenresByFilmId(1);
        assertTrue(genres.isEmpty());
    }

    // Test 7: Salvarea cu succes a unui nou film
    @Test
    public void testSaveFilm() {
        doNothing().when(filmRepository).insertFilm(anyString(), any(LocalDate.class), anyInt(), anyString());

        filmService.saveFilm("New Movie", LocalDate.of(2024, 1, 1), 500000, "A great movie");

        verify(filmRepository, times(1)).insertFilm(
                eq("New Movie"),
                eq(LocalDate.of(2024, 1, 1)),
                eq(500000),
                eq("A great movie")
        );
    }

    // Test 8: Stergerea cu succes a unui film
    @Test
    public void testDeleteFilm() {
        doNothing().when(filmRepository).deleteFilm(1);

        filmService.deleteFilm(1);

        verify(filmRepository, times(1)).deleteFilm(1);
    }

    // Test 9: Stergerea unui film care nu este gasit
    @Test
    public void testDeleteFilmNotFound() {
        doThrow(new ResponseStatusException(HttpStatus.NOT_FOUND, "Film not found"))
                .when(filmRepository).deleteFilm(1);

        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            filmService.deleteFilm(1);
        });

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }

    // Test 10: Modificarea rating-ului unui film
    @Test
    public void testUpdateRating() {
        doNothing().when(filmRepository).updateRating(1);
        filmService.updateRating(1);
        verify(filmRepository, times(1)).updateRating(1);
    }
}

/** Clasa pentru Service de Actori
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Services;

import com.example.appfilme.Entities.Film;
import com.example.appfilme.Repositories.FilmRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Transactional
@Service
public class FilmService {
    private final FilmRepository filmRepository;

    public FilmService(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    // Fetch all films
    public List<Film> getAllFilms() {
        return filmRepository.findAllFilms();
    }

    // Fetch film by ID
    public Film getFilmById(Integer id) {
        return filmRepository.findFilmById(id);
    }

    // Fetch a film with genres by ID using custom query
    public List<String> getGenresByFilmId(Integer id) {
        return filmRepository.findGenresByFilmId(id);
    }

    public List<Map<String, Object>> getActorsByFilmId(int filmId) {
        return filmRepository.findActorsByFilmId(filmId);
    }

    public Map<String, Object> getDirectorsByFilmId(int filmId) {
        return filmRepository.findDirectorByFilmId(filmId);
    }

    public List<String> findMostFilmsAbove8(){
        return filmRepository.findMostFilmsAbove8();
    }

    public List<String> findDiresctorsWithFilmsAbove8(){
        return filmRepository.findDiresctorsWithFilmsAbove8();
    }
    public String getDirectorByFilmId(Integer id) {
        // Ensure the film exists
        Film film = filmRepository.findFilmById(id);
        if (film == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Film not found");
        }

        // Fetch the director
        String director = filmRepository.findDirectorByFilmId(id);
        if (director == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Director not found for the given film");
        }
        return director;
    }

    public void updateRating(Integer filmId) {
        filmRepository.updateRating(filmId);
    }

    public List<Map<String, Object>> getMostReviewedFilms(){
        return filmRepository.findMostReviewedFilms();
    }

    public void saveFilm( String title, LocalDate releaseDate, Integer budget, String description) {
        filmRepository.insertFilm( title, releaseDate, budget, description);
    }

    @Transactional
    public void deleteFilm(Integer id) {
        filmRepository.deleteFilm(id);
    }

    public boolean existsById(Integer id) {
        return filmRepository.existsById(id);
    }

    public List<Film> getAllFilmsOrdered(String orderBy) {
        return filmRepository.findAllFilmsOrdered(orderBy);
    }
}

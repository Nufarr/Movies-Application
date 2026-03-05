/** Clasa pentru Controller de Filme
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Entities.Film;
import com.example.appfilme.Entities.Review;
import com.example.appfilme.Services.FilmService;
import com.example.appfilme.Services.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/films")
public class FilmController {

    // Servicii pentru gestionarea logicii legate de filme și recenzii.
    private final FilmService filmService;
    private final ReviewService reviewService;

    // Injecție de dependență pentru serviciile FilmService și ReviewService.
    public FilmController(FilmService filmService, ReviewService reviewService) {
        this.filmService = filmService;
        this.reviewService = reviewService;
    }

    /**
     * Afișează detaliile unui film specificat prin ID.
     * Actualizează rating-ul filmului înainte de a încărca datele.
     * @param id ID-ul filmului.
     * @param model Obiectul Model pentru a transmite date către view.
     * @return Numele șablonului Thymeleaf ("film-details").
     */
    @GetMapping("/{id}")
    public String getFilmDetails(@PathVariable Integer id, Model model) {
        try {
            filmService.updateRating(id); // Actualizează rating-ul filmului.
            Film film = filmService.getFilmById(id);
            if (film == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Film not found");
            }
            // Obține genuri, actori, regizor și recenzii asociate filmului.
            List<String> genres = filmService.getGenresByFilmId(id);
            List<Map<String, Object>> actors = filmService.getActorsByFilmId(id);
            Map<String, Object> director = filmService.getDirectorsByFilmId(id);
            List<Review> reviews = reviewService.getReviewByFilmId(id);
            List<String> reviewer = reviewService.getNameOfReviewer(id);


            // Adaugă datele obținute în model.
            model.addAttribute("film", film);
            model.addAttribute("genres", genres);
            model.addAttribute("director", director);
            model.addAttribute("actors", actors);
            model.addAttribute("reviews", reviews);
            model.addAttribute("reviewer", reviewer);
            return "film-details";
        } catch (ResponseStatusException e) {
            throw e; // Propagă erorile 404.
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred while fetching film details.");
            return "error-page"; // Pagina de eroare în caz de excepții.
        }
    }

    /**
     * Listează toate filmele disponibile, ordonate după un criteriu specificat.
     * @param orderBy Criteriul de sortare (implicit: "name").
     * @param model Obiect Model pentru a transmite date către view.
     * @return Numele șablonului Thymeleaf ("film-list").
     */
    @GetMapping
    public String getAllFilms(@RequestParam(name = "orderBy", defaultValue = "name") String orderBy, Model model) {
        try {
            List<Film> films = filmService.getAllFilmsOrdered(orderBy);
            if (films.isEmpty()) {
                model.addAttribute("error", "No films available.");
            }
            model.addAttribute("films", films);
            return "film-list";
        } catch (Exception e) {
            model.addAttribute("error", "An error occurred while fetching the films.");
            return "error-page";
        }
    }

    /**
     * Returnează un film specific prin ID (endpoint API).
     * @param id ID-ul filmului.
     * @return Obiectul Film.
     */
    @GetMapping("/api/{id}")
    @ResponseBody
    public Film getFilmByIdApi(@PathVariable Integer id) {
        try {
            Film film = filmService.getFilmById(id);
            if (film == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Film not found.");
            }
            return film;
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "An error occurred while fetching the film.");
        }
    }

    /**
     * Returnează lista genurilor asociate unui film specific prin ID (endpoint API).
     * @param id ID-ul filmului.
     * @return Lista genurilor.
     */
    @GetMapping("/api/genres/{id}")
    @ResponseBody
    public List<String> getFilmWithGenresByIdApi(@PathVariable Integer id) {
        try {
            List<String> genres = filmService.getGenresByFilmId(id);
            if (genres.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.NO_CONTENT, "No genres available for this film.");
            }
            return genres;
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "An error occurred while fetching genres.");
        }
    }

    /**
     * Returnează regizorul unui film specific prin ID (endpoint API).
     * @param id ID-ul filmului.
     * @return Numele regizorului.
     */
    @GetMapping("/api/director/{id}")
    @ResponseBody
    public String getDirectorByFilmIdApi(@PathVariable Integer id) {
        try {
            String director = filmService.getDirectorByFilmId(id);
            if (director == null || director.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.NO_CONTENT, "Director not found for this film.");
            }
            return director;
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "An error occurred while fetching the director.");
        }
    }

    /**
     * Returnează lista actorilor asociați unui film specific prin ID (endpoint API).
     * @param id ID-ul filmului.
     * @return Lista actorilor sub formă de mapări (cheie-valoare).
     */
    @GetMapping("/api/{id}/actors")
    @ResponseBody
    public List<Map<String, Object>> getFilmActors(@PathVariable int id) {
        try {
            List<Map<String, Object>> actors = filmService.getActorsByFilmId(id);
            if (actors.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.NO_CONTENT, "No actors found for this film.");
            }
            return actors;
        } catch (ResponseStatusException e) {
            throw e;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "An error occurred while fetching actors.");
        }
    }

    /**
     * Returnează lista celor mai recenzate filme (endpoint API).
     * @return Lista celor mai recenzate filme.
     */
    @GetMapping("/api/most-reviewed-films")
    @ResponseBody
    public List<Map<String, Object>> getMostReviewedFilms() {
        return filmService.getMostReviewedFilms();
    }

    @GetMapping("/api/films-scor-above-8")
    @ResponseBody
    public List<String> findMostFilmsAbove8() {
        return filmService.findMostFilmsAbove8();
    }

    @GetMapping("/api/directors-with-films-above-8")
    @ResponseBody
    public List<String> findDiresctorsWithFilmsAbove8() {
        return filmService.findDiresctorsWithFilmsAbove8();
    }

    /**
     * Returnează toate filmele disponibile, ordonate după un criteriu specificat (endpoint API).
     * @param orderBy Criteriul de sortare (implicit: "name").
     * @return Lista de filme ordonată.
     */
    @GetMapping("/api/all")
    @ResponseBody
    public List<Film> getAllFilmsApi(@RequestParam(name = "orderBy", defaultValue = "name") String orderBy) {
        try {
            return filmService.getAllFilmsOrdered(orderBy);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "An error occurred while fetching films.");
        }
    }


}

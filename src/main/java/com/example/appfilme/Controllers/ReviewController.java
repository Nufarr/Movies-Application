/** Clasa pentru Controller de Review
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Entities.Review;
import com.example.appfilme.Entities.ReviewPK;
import com.example.appfilme.Repositories.ReviewRepository;
import com.example.appfilme.Services.ReviewService;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/reviews")
public class ReviewController {
    // Service-ul pentru gestionarea logicii aplicației legate de recenzii.
    private final ReviewService reviewService;

    // Injecție de dependență prin constructor pentru ReviewService.
    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    /**
     * Returnează lista tuturor recenziilor în format JSON (endpoint API).
     * @param model Obiect Model din Spring (nu este utilizat în această metodă).
     * @return Lista tuturor recenziilor.
     */
    @GetMapping("/api")
    @ResponseBody
    public List<Review> getAllReviews(Model model) {
        return reviewService.getAllReviews();
    }

    /**
     * Salvează o recenzie pe baza parametrilor primiți din formular.
     * După salvare, redirecționează utilizatorul către pagina filmului recenzat.
     * @param filmId ID-ul filmului recenzat.
     * @param userId ID-ul utilizatorului care face recenzia.
     * @param score Scorul acordat filmului.
     * @param description Descrierea recenziei.
     * @return Redirecționare către pagina filmului.
     */
    @PostMapping("/submit")
    public String submitReview(@RequestParam("filmId") Integer filmId,
                               @RequestParam("userId") Integer userId,
                               @RequestParam("score") double score,
                               @RequestParam("description") String description) {
        reviewService.saveReview(filmId, userId, score, description);
        return "redirect:/films/" + filmId;
    }

    /**
     * Șterge o recenzie bazată pe ID-ul filmului și ID-ul utilizatorului.
     * Redirecționează utilizatorul înapoi la pagina detaliilor filmului.
     * @param idFilm ID-ul filmului recenzat.
     * @param idUser ID-ul utilizatorului care a făcut recenzia.
     * @return Redirecționare către pagina filmului.
     */
    @PostMapping("/delete")
    public String deleteReview(@RequestParam("idFilm") Integer idFilm,
                               @RequestParam("idUser") Integer idUser) {
        reviewService.deleteReview(idFilm, idUser);
        return "redirect:/films/" + idFilm;
    }

    /**
     * Returnează o recenzie specifică pe baza ID-ului filmului și ID-ului utilizatorului (endpoint API).
     * @param idFilm ID-ul filmului.
     * @param idUser ID-ul utilizatorului.
     * @return Obiectul Review găsit.
     */
    @GetMapping("/api/{idFilm}/{idUser}")
    @ResponseBody
    public Review getReviewByIdAPI(@PathVariable("idFilm") Integer idFilm,
                                   @PathVariable("idUser") Integer idUser) {
        return reviewService.getReviewById(idFilm, idUser);
    }

    /**
     * Actualizează o recenzie existentă bazată pe parametrii primiți din formular.
     * Redirecționează utilizatorul înapoi la pagina filmului.
     * @param idFilm ID-ul filmului recenzat.
     * @param idUser ID-ul utilizatorului care face recenzia.
     * @param score Noul scor acordat filmului.
     * @param description Noua descriere a recenziei.
     * @return Redirecționare către pagina filmului.
     */
    @PostMapping("/edit")
    public String editReview(@RequestParam("idFilm") Integer idFilm,
                             @RequestParam("idUser") Integer idUser,
                             @RequestParam("score") double score,
                             @RequestParam("description") String description) {
        reviewService.updateReview(idFilm, idUser, score, description);
        return "redirect:/films/" + idFilm;
    }

    /**
     * Șterge o recenzie specifică printr-un apel API.
     * @param idFilm ID-ul filmului recenzat.
     * @param idUser ID-ul utilizatorului care a făcut recenzia.
     * @return Mesaj de succes.
     */
    @DeleteMapping("/api/{idFilm}/{idUser}")
    @ResponseBody
    public String deleteReviewAPI(@PathVariable("idFilm") Integer idFilm,
                                  @PathVariable("idUser") Integer idUser) {
        reviewService.deleteReview(idFilm, idUser);
        return "Review șters cu succes!";
    }

    /**
     * Actualizează o recenzie printr-un apel API.
     * @param idFilm ID-ul filmului recenzat.
     * @param idUser ID-ul utilizatorului care face recenzia.
     * @param score Noul scor acordat filmului.
     * @param description Noua descriere a recenziei.
     * @return Mesaj de succes.
     */
    @PostMapping("/api/edit")
    @ResponseBody
    public String editReviewAPI(@RequestParam("idFilm") Integer idFilm,
                                @RequestParam("idUser") Integer idUser,
                                @RequestParam("score") double score,
                                @RequestParam("description") String description) {
        reviewService.updateReview(idFilm, idUser, score, description);
        return "Review actualizat cu succes!";
    }
}
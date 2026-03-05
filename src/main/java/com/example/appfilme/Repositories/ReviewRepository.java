/** Clasa pentru Repository de Review-uri
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Repositories;

import com.example.appfilme.Entities.Review;
import com.example.appfilme.Entities.ReviewPK;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface ReviewRepository extends JpaRepository<Review, ReviewPK> {
    // Selecteaza toate informatiile despre un review
    @Query(value = "SELECT * FROM review", nativeQuery = true)
    List<Review> findAllReviews();

    // Selecteaza un review la un film specific date de un anume utilizator
    @Query(value = "SELECT * FROM review " +
            "WHERE id_film = :idFilm AND id_utilizator = :idUser", nativeQuery = true)
    Review findReviewById(@Param("idFilm") Integer idFilm, @Param("idUser") Integer idUser);

    @Query(value = "SELECT * FROM review " +
            "WHERE id_film = :filmId", nativeQuery = true)
    List<Review> findReviewsByFilmId(@Param("filmId") int filmId);

    // Adauga un review nou
    @Modifying
    @Transactional
    @Query(value = "INSERT INTO review (id_film, id_utilizator, scor, descriere)" +
                    " VALUES(:filmId, :userId, :score, :description)", nativeQuery = true)
    void saveReview(@Param("filmId") Integer filmId,
                    @Param("userId") Integer userId,
                    @Param("score") double score,
                    @Param("description") String description);

    // Cauta numele unui reviewer
    @Query(value = "SELECT nume FROM review r " +
            "JOIN utilizator u ON r.id_utilizator = u.id_utilizator " +
            "WHERE id_film = :filmId", nativeQuery = true)
    List<String> findNameOfReviewer(@Param("filmId") Integer filmId);

    // Sterge un review
    @Modifying
    @Query(value = "DELETE FROM review " +
            "WHERE id_film = :filmId AND id_utilizator = :userId", nativeQuery = true)
    void deleteReviewById(@Param("filmId") Integer filmId, @Param("userId") Integer userId);

    // Editeaza un review
    @Modifying
    @Query(value = "UPDATE review SET descriere = :description, scor = :score " +
            "WHERE id_film = :idFilm AND id_utilizator = :idUser", nativeQuery = true)
    void updateReviewById(@Param("idFilm") Integer idFilm,
                          @Param("idUser") Integer idUser,
                          @Param("score") double score,
                          @Param("description") String description);

    @Query(value = "SELECT * FROM film f " +
            "WHERE NOT EXISTS (" +
            "SELECT 1 FROM review r " +
            "WHERE r.id_film = :idFilm)",nativeQuery = true)
    boolean existsFilmReviewsById(@Param("idFilm") Integer idFilm);



}

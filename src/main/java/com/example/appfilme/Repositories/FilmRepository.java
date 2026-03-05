/** Clasa pentru Repository de Filme
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Repositories;

import com.example.appfilme.Entities.Film;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Repository
public interface FilmRepository extends JpaRepository<Film, Integer> {

    // Selectoaza toate informatiile despre toate filmele
    @Query(value = "SELECT * FROM film", nativeQuery = true)
    List<Film> findAllFilms();

    // Selectoaza toate informatiile despre filmul cu id-ul cerut
    @Query(value = "SELECT * FROM film " +
            "WHERE id_film = :id", nativeQuery = true)
    Film findFilmById(@Param("id") Integer id);

    // Selecteaza genurile pentru id-ul filmului cerut
    @Query(value = "SELECT g.denumire FROM film f " +
            "JOIN genfilm fg ON f.id_film = fg.id_film " +
            "JOIN gen g ON fg.id_gen = g.id_gen " +
            "WHERE f.id_film = :id", nativeQuery = true)
    List<String> findGenresByFilmId(@Param("id") Integer id);

    // Selecteaza actor-ul pentru id-ul filmului cerut
    @Query(value = """
            SELECT id_actor AS id, CONCAT(prenume, ' ', nume) AS name
            FROM actor
            WHERE id_actor IN (
                SELECT id_actor
                FROM distributie d
                WHERE id_film = :filmId
            )
            """, nativeQuery = true)
    List<Map<String, Object>> findActorsByFilmId(@Param("filmId") int filmId);



    // Selecteaza numele complet al unui director
    @Query(value = "SELECT d.nume || ' ' || d.prenume AS numecomplet FROM film f " +
            "JOIN director d ON f.id_director = d.id_director " +
            "WHERE f.id_film = :id", nativeQuery = true)
    String findDirectorByFilmId(@Param("id") Integer id);

    // Actualizeaza scorul unui film (atunci cand se incarca pagina
    @Modifying
    @Query(value = "UPDATE film SET rating = subquery.avg_score " +
            "FROM (" +
            "SELECT id_film, AVG(scor) AS avg_score FROM review GROUP BY id_film) subquery " +
            "WHERE film.id_film = subquery.id_film AND film.id_film = :id",nativeQuery = true)
    void updateRating(@Param("id") Integer id);

    // Afiseaza top 10 filme cu cele mai multe review-uri
    @Query(value = """
    SELECT f.id_film AS filmId, f.denumire AS filmName, COUNT(r.id_utilizator) AS reviewCount
    FROM film f
    JOIN review r ON f.id_film = r.id_film
    GROUP BY f.id_film, f.denumire
    ORDER BY reviewCount DESC
    LIMIT 10
    """, nativeQuery = true)
    List<Map<String, Object>> findMostReviewedFilms();

    // Selecteaza direcctor-ul pentru id-ul filmului cerut cu numele complet
    @Query(value = """
            SELECT d.id_director AS id, CONCAT(prenume, ' ', nume) AS name
            FROM director d
            WHERE d.id_director IN (
                SELECT f.id_director
                FROM film f
                WHERE id_film = :filmId
            )
            """, nativeQuery = true)
    Map<String, Object> findDirectorByFilmId(@Param("filmId") int filmId);

    @Query(value = """
    SELECT denumire FROM film
    WHERE rating >= (
    SELECT AVG(scor) FROM review
    JOIN film ON review.id_film = film.id_film
    );
    """, nativeQuery = true)
    List<String> findMostFilmsAbove8();

    @Query(value = """

            SELECT prenume, nume
        FROM director
        WHERE id_director IN (
        SELECT id_director
        FROM film
        WHERE rating >= ALL (
            SELECT rating FROM film
        )
    );
    """, nativeQuery = true)
    List<String> findDiresctorsWithFilmsAbove8();


    // Creeaza un film nou (fara detalii tip director care sunt cu legatura la alte tabele)
    @Modifying
    @Transactional
    @Query(value = "INSERT INTO film (id_director, denumire, data_aparitie, rating, buget, descriere) VALUES(1, :title, :releaseDate, 0, :budget, :description)", nativeQuery = true)
    void insertFilm(@Param("title") String title,
                    @Param("releaseDate") LocalDate releaseDate,
                    @Param("budget") Integer budget,
                    @Param("description") String description);

    // Sterge un film
    @Modifying
    @Query(value = "DELETE FROM film WHERE id_film = :filmId", nativeQuery = true)
    void deleteFilm(@Param("filmId") Integer filmId);

    @Query(value = """
    SELECT *
    FROM film
    ORDER BY
        CASE WHEN :orderBy = 'releaseYear' THEN EXTRACT(YEAR FROM data_aparitie) END ASC,
        CASE WHEN :orderBy = 'name' THEN denumire END ASC
    """, nativeQuery = true)
    List<Film> findAllFilmsOrdered(@Param("orderBy") String orderBy);


}


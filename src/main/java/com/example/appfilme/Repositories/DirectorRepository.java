/** Clasa pentru Repository de Directori
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Repositories;

import com.example.appfilme.Entities.Director;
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
public interface DirectorRepository extends JpaRepository<Director, Integer> {

    // Custom SQL Query to find all films
    @Query(value = "SELECT * FROM director", nativeQuery = true)
    List<Director> getAllDirectors();

    @Query(value = "SELECT * FROM director d" +
            " WHERE id_director = :directorId ORDER BY d.nume, d.prenume", nativeQuery = true)
    Director findDirectorById(@Param("directorId") int directorId);

    @Query(value = """
            SELECT f.id_film AS id, denumire
            FROM film f
            WHERE id_film IN(
                SELECT f.id_film
                FROM film f
                WHERE f.id_director = :directorId
            )
            """, nativeQuery = true)
    List<Map<String, Object>> findFilmsByDirectorId(@Param("directorId") int directorId);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO director (nume, prenume, data_nasterii, sex, nationalitate) VALUES(:lastName, :firstName, :birthDate, :gender, :nationality)", nativeQuery = true)
    void insertDirector(@Param("lastName") String lastName,
                     @Param("firstName") String firstName,
                     @Param("birthDate") LocalDate birthDate,
                     @Param("gender") char gender,
                     @Param("nationality") String nationality);

    @Modifying
    @Query(value = "DELETE FROM director WHERE id_director = :directorId", nativeQuery = true)
    void deleteDirector(@Param("directorId") Integer directorId);

}


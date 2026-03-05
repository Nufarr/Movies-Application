/** Clasa pentru Repository de Actori
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Repositories;

import com.example.appfilme.Entities.Actor;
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
public interface QueryActorRepository extends JpaRepository<Actor, Integer> {

    //Selecteaza toate informatiile despre toti actorii
    @Query(value = "SELECT * FROM actor", nativeQuery = true)
    List<Actor> findAllActors();

    // Selecteaza toate informatiile despre actorul cu id-ul dat
    @Query(value = "SELECT * FROM actor a " +
            "WHERE a.id_actor = :id", nativeQuery = true)
    Actor findActor(@Param("id") Integer id);

    // Selecteaza filmele in care a jucat actorul cu id-ul dat
    @Query(value = "SELECT f.denumire FROM film f" +
            " JOIN distributie d ON f.id_film = d.id_film" +
            " JOIN actor a ON d.id_actor = a.id_actor" +
            " WHERE a.id_actor = :id", nativeQuery = true)
    List<String> findFilmsByIdActor(@Param("id") Integer id);

    // Selecteaza filmele in care a jucart actorul cu id-ul dat
    @Query(value = """
            SELECT id_film AS id, denumire
            FROM film
            WHERE id_film IN (
                SELECT id_film
                FROM distributie d
                WHERE id_actor = :actorId
            )
            """, nativeQuery = true)
    List<Map<String, Object>> findFilmsByActorId(@Param("actorId") int actorId);

    // Creeaza un actor nou
    @Modifying
    @Transactional
    @Query(value = "INSERT INTO actor (nume, prenume, data_nasterii, sex, nationalitate) VALUES(:lastName, :firstName, :birthDate, :gender, :nationality)", nativeQuery = true)
    void insertActor(@Param("lastName") String lastName,
                    @Param("firstName") String firstName,
                    @Param("birthDate") LocalDate birthDate,
                    @Param("gender") char gender,
                    @Param("nationality") String nationality);

    // Sterge un actor
    @Modifying
    @Query(value = "DELETE FROM actor WHERE id_actor = :actorId", nativeQuery = true)
    void deleteActor(@Param("actorId") Integer actorId);
}

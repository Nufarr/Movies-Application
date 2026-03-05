/** Clasa pentru Repository de Genuri
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Repositories;

import com.example.appfilme.Entities.Gen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface GenRepository extends JpaRepository<Gen, Integer> {
    //Selecteaza toate onformatiile despre toate genurile
    @Query(value = "SELECT * from gen", nativeQuery = true)
    List<Gen> findAllGens();

    //Selecteaza un gen in functie de un id dat
    @Query(value = "SELECT * FROM gen " +
            "WHERE id_gen = :genId", nativeQuery = true)
    Gen findGenById(int genId);

    //Selecteaza filmele in functie de id-ul unui gen dat
    @Query(value = """
            SELECT id_film AS id, denumire
            FROM film
            WHERE id_film IN (
                SELECT id_film
                FROM genfilm gf
                WHERE id_gen = :genId
            )
            """, nativeQuery = true)
    List<Map<String, Object>> findFilmsByGenId(@Param("genId") int genId);

}

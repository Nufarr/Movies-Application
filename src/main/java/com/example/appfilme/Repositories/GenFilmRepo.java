/** Clasa pentru Repository de GenFilm
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Repositories;

import com.example.appfilme.Entities.GenFilm;
import com.example.appfilme.Entities.GenFilmPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GenFilmRepo extends JpaRepository<GenFilm, GenFilmPK> {
    @Query(value = "SELECT * FROM genfilm", nativeQuery = true)
    List<GenFilm> findAllGenFilms();
}

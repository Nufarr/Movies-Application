/** Clasa pentru Service de GenFilm
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Services;

import com.example.appfilme.Entities.GenFilm;
import com.example.appfilme.Repositories.GenFilmRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GenFilmService {

    private final GenFilmRepo genFilmRepo;

    public GenFilmService(GenFilmRepo genFilmRepo) {
        this.genFilmRepo = genFilmRepo;
    }

    public List<GenFilm> getAllGenFilms() {
        return genFilmRepo.findAllGenFilms();
    }
}

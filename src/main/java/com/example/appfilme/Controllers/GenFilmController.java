/** Clasa pentru Controller de GenFilm
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Entities.GenFilm;
import com.example.appfilme.Services.GenFilmService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/genfilms/api")
public class GenFilmController {

    private final GenFilmService genFilmService;

    public GenFilmController(GenFilmService genFilmService) {
        this.genFilmService = genFilmService;
    }

    @GetMapping("/all")
    @ResponseBody
    public List<GenFilm> getAllGenFilms() {
        return genFilmService.getAllGenFilms();
    }
}

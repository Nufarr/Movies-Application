/** Clasa pentru Controller de Directori
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Entities.Actor;
import com.example.appfilme.Services.DirectorService;
import com.example.appfilme.Entities.Director;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/directors")
public class DirectorController {

    private final DirectorService directorService;

    public DirectorController(DirectorService directorService) {
        this.directorService = directorService;
    }

    // For Thymeleaf rendering (views)
    @GetMapping()
    public String getAllDirectors(Model model) {
        List<Director> directors = directorService.getAllDirectors();
        model.addAttribute("directors", directors);
        return "director-list";
    }

    @GetMapping("/{id}")
    public String getActor(@PathVariable Integer id,Model model) {
        Director director = directorService.getDirectorById(id);
        String gender = "nu se cunoaste";
        if(director.getGender() == 'F')
            gender = "Feminin";
        if(director.getGender() == 'M')
            gender = "Masculin";
        List<Map<String, Object>> films = directorService.getFilmsByDirectorId(id);
        model.addAttribute("films", films);
        model.addAttribute("gender", gender);
        model.addAttribute("director", director);
        return "director-details";
    }

    // For API requests (JSON response)
    @GetMapping("/api/all")
    @ResponseBody
    public List<Director> getAllDirectorsApi() {
        return directorService.getAllDirectors(); // Return data as JSON
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public Director getDirectorById(@PathVariable Integer id) {
        return directorService.getDirectorById(id);
    }

    @GetMapping("/api/{id}/films")
    @ResponseBody
    public List<Map<String, Object>> getFilms(@PathVariable Integer id) {
        return directorService.getFilmsByDirectorId(id);
    }
}


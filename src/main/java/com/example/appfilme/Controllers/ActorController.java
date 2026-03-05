/** Clasa pentru Controller de Actori
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Services.ActorService;
import com.example.appfilme.Entities.Actor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

@Controller
@RequestMapping("/actors")
public class ActorController {
    private final ActorService actorService;

    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    @GetMapping
    public String getAllActors(Model model) {
        List<Actor> actors = actorService.getAllActors();
        model.addAttribute("actors", actors);
        return "actors-list";
    }

    @GetMapping("/{id}")
    public String getActor(@PathVariable Integer id,Model model) {
        Actor actor = actorService.getActorById(id);
        String genderString = "nu se cunoaste";
        if(actor.getGender() == 'F') {
            genderString = "Feminin";
        }
        if(actor.getGender() == 'M')
            genderString = "Masculin";
        List<Map<String, Object>> films = actorService.getFilmsByActorId(id);
        model.addAttribute("films", films);
        model.addAttribute("gender", genderString);
        model.addAttribute("actor", actor);
        return "actors-details";
    }

    @GetMapping("/api/all")
    @ResponseBody
    public List<Actor> getAllActors() {
        return actorService.getAllActors();
    }

    @GetMapping("/api/{id}/films")
    @ResponseBody
    public List<Map<String, Object>> getFilms(@PathVariable Integer id) {
        return actorService.getFilmsByActorId(id);
    }
}

/** Clasa pentru Controller de Genuri
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Entities.Gen;
import com.example.appfilme.Services.GenService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/gens")
public class GenController {
    private final GenService genService;

    public GenController(GenService genService) {
        this.genService = genService;
    }

    @GetMapping
    public String getAllGens(Model model) {
        List<Gen> gens = genService.getAllGens();
        model.addAttribute("gens", gens); // Add films to the model
        return "gen-list"; // Return Thymeleaf template name
    }

    @GetMapping("/{id}")
    public String getAllGens(@PathVariable Integer id, Model model) {
        Gen gen = genService.getGenById(id);
        model.addAttribute("gen", gen); // Add films to the model
        List<Map<String, Object>> films = genService.getFilmsByGen(id);
        model.addAttribute("films", films);
        return "gen-films"; // Return Thymeleaf template name
    }

    @GetMapping("/api/all")
    @ResponseBody
    public List<Gen> getAllGensAPI() {
        return genService.getAllGens();
    }

    @GetMapping("/api/{id}")
    @ResponseBody
    public Gen getGenByIDAPI(@PathVariable Integer id) {
        return genService.getGenById(id);
    }
}

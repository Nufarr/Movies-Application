/** Clasa pentru Controller de Administratori
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Entities.Film;
import com.example.appfilme.Entities.User;
import com.example.appfilme.Services.ActorService;
import com.example.appfilme.Services.DirectorService;
import com.example.appfilme.Services.FilmService;
import com.example.appfilme.Services.UserService;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final FilmService filmService;
    private final ActorService actorService;
    private final UserService userService;
    private final DirectorService directorService;

    public AdminController(FilmService filmService, ActorService actorService, UserService userService, DirectorService directorService) {
        this.filmService = filmService;
        this.actorService = actorService;
        this.userService = userService;
        this.directorService = directorService;
    }

    @GetMapping("/add-film")
    public String showAddFilmForm() {
        return "add-film";
    }

    @GetMapping("/add-director")
    public String showAddDirectorForm() {
        return "add-director";
    }

    @GetMapping("/add-actor")
    public String showAddActorForm() {
        return "add-actor";
    }

    @PostMapping("/add-film")
    @ResponseBody
    public String addFilm(@RequestParam String title,
                          @RequestParam LocalDate releaseDate,
                          @RequestParam Integer budget,
                          @RequestParam String description, @RequestParam String adminEmail) {
        System.out.println("Received Film: " + title);
        if (!isAdmin(adminEmail)) {
            return "Access denied: Only admins can add films. <a href=/films>Back to Film List</a>";
        }

        filmService.saveFilm(title, releaseDate, budget, description);
        return "Film added successfully! <a href=/films>Back to Film List</a>";
    }

    @PostMapping("/delete-film/{id}")
    @ResponseBody
    public String deleteFilm(@PathVariable Integer id, @RequestParam String adminEmail) {
        if (!isAdmin(adminEmail)) {
            return "Access denied: Only admins can delete films. <a href=/films>Back to Film List</a>";
        }
        if (!filmService.existsById(id)) {
            return "Error: Film with ID " + id + " does not exist. <a href=/films>Back to Film List</a>";
        }
            filmService.deleteFilm(id);
        return "Film deleted successfully! <a href=/films>Back to Film List</a>";
    }


    @PostMapping("/add-actor")
    @ResponseBody
    public String addActor(@RequestParam String lastName,
                          @RequestParam String firstName,
                          @RequestParam LocalDate birthDate,
                          @RequestParam char gender,
                          @RequestParam String nationality, @RequestParam String adminEmail) {
        System.out.println("Received Actor: " + firstName + " " + lastName);
        if (!isAdmin(adminEmail)) {
            return "Access denied: Only admins can add actors. <a href=/actors>Back to Actor List</a>";
        }
        actorService.saveActor(lastName, firstName, birthDate, gender, nationality);
        return "Actor added successfully! <a href=/actors>Back to Actor List</a>";
    }

    @PostMapping("/delete-actor/{id}")
    @ResponseBody
    public String deleteActor(@PathVariable Integer id, @RequestParam String adminEmail) {
        if (!isAdmin(adminEmail)) {
            return "Access denied: Only admins can delete actors. <a href=/actors>Back to Actor List</a>";
        }
        if (!actorService.existsById(id)) {
            return "Error: Actor with ID " + id + " does not exist.";
        }
        actorService.deleteActor(id);
        return "Actor deleted successfully! <a href=/actors>Back to Actor List</a>";
    }

    @PostMapping("/add-director")
    @ResponseBody
    public String addDirector(@RequestParam String lastName,
                           @RequestParam String firstName,
                           @RequestParam LocalDate birthDate,
                           @RequestParam char gender,
                           @RequestParam String nationality, @RequestParam String adminEmail) {
        System.out.println("Received Director: " + firstName + " " + lastName);
        if (!isAdmin(adminEmail)) {
            return "Access denied: Only admins can add directors. <a href=/directors>Back to Director List</a>";
        }
        directorService.saveDirector(lastName, firstName, birthDate, gender, nationality);
        return "Director added successfully! <a href=/directors>Back to Director List</a>";
    }

    @PostMapping("/delete-director/{id}")
    @ResponseBody
    public String deleteDirector(@PathVariable Integer id, @RequestParam String adminEmail) {
        if (!isAdmin(adminEmail)) {
            return "Access denied: Only admins can delete directors. <a href=/directors>Back to Director List</a>";
        }
        if (!directorService.existsById(id)) {
            return "Error: Director with ID " + id + " does not exist. <a href=/directors>Back to Director List</a>";
        }
        directorService.deleteDirector(id);
        return "Director deleted successfully! <a href=/directors>Back to Director List</a>";
    }

    private boolean isAdmin(String email) {
        Optional<User> user = userService.getByEmail(email);
        if (user.isEmpty()) {
            System.out.println("User not found for email: " + email);
            return false;
        }

        String role = user.get().getRole();
        if (role == null) {
            System.out.println("Role is null for user with email: " + email);
            return false;
        }
        return role.equals("ADMIN");
    }


}

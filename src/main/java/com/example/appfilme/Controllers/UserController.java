/** Clasa pentru Controller de Utilizatori
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Entities.User;
import com.example.appfilme.Services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/api/all")
    @ResponseBody
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @DeleteMapping("/api/{id}")
    @ResponseBody
    public String deleteUser(@PathVariable int id) {
        userService.deleteUserById(id);
        return "Review deleted successfully!";
    }

    @GetMapping("/api/reviewed-films/{id}")
    @ResponseBody
    public List<Map<String, Object>> getReviewedFilms(@PathVariable int id) {
        return userService.getFilmsReviewedByUser(id);
    }
}

/** Clasa pentru Controller de Login
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Entities.User;
import com.example.appfilme.Services.LoginService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    // Display the login page
    @GetMapping("/login")
    public String showLoginPage(HttpSession session, Model model) {
        if (session.getAttribute("user") != null) {
            // User is already logged in
            return "redirect:/"; // Redirect to the home page or dashboard
        }
        return "login";
    }

    // Handle the login form submission
    @PostMapping("/login")
    public String login(@RequestParam("email") String email,
                        @RequestParam("password") String password,
                        Model model,
                        HttpSession session) {
        Optional<User> user = loginService.authenticateUser(email, password);

        if (user.isPresent()) {
            session.setAttribute("user", user.get()); // Store the user in the session
            return "redirect:/"; // Redirect to the home page
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login"; // Show the login page again with an error message
        }
    }

    // Handle logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Clear the session
        return "redirect:/login"; // Redirect to the login page
    }
}

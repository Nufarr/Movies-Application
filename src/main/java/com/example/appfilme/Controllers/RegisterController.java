/** Clasa pentru Controller de Register
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Services.RegisterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegisterController {

    private final RegisterService registerService;

    public RegisterController(RegisterService registerService) {
        this.registerService = registerService;
    }

    // Display the registration page
    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }

    // Handle the registration form submission
    @PostMapping("/register")
    public String register(@RequestParam("name") String name,
                           @RequestParam("email") String email,
                           @RequestParam("password") String password,
                           Model model) {
        String passwordValidationMessage = validatePassword(password);
        if (passwordValidationMessage != null) {
            model.addAttribute("error", passwordValidationMessage);
            return "register"; // Return to the registration page with an error message
        }

        boolean registrationSuccessful = registerService.registerUser(name, email, password);

        if (registrationSuccessful) {
            return "redirect:/login"; // Redirect to login page after successful registration
        } else {
            model.addAttribute("error", "Email already exists. Please choose a different one.");
            return "register"; // Show the register page again with an error message
        }

    }
    private String validatePassword(String password) {
        if(password.isEmpty()) {
            return null;
        }
        boolean hasUpperCase = false;
        boolean hasLowerCase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        for (int i = 0; i < password.length(); i++) {
            if (Character.isUpperCase(password.charAt(i))) {
                hasUpperCase = true;
            } else if (Character.isLowerCase(password.charAt(i))) {
                hasLowerCase = true;
            } else if (Character.isDigit(password.charAt(i))) {
                hasDigit = true;
            } else if (!Character.isLetterOrDigit(password.charAt(i))) {
                hasSpecial = true;
            }
        }

        if (password.length() < 8) {
            return "Parola trebuie sa contina cel putin 8 caractere.";
        }
        if (!hasUpperCase) {
            return "Parola trebuie sa contina cel putin o litera mare.";
        }
        if (!hasLowerCase) {
            return "Parola trebuie sa contina cel putin o litera mire.";
        }
        if (!hasDigit) {
            return "Parola trebuie sa contina cel putin o cifra";
        }
        if (!hasSpecial) {
            return "Parola trebuie sa contina cel putin un caracter special";
        }
        return null;
    }
}

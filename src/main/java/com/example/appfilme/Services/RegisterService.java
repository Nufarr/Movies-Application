/** Clasa pentru Service de Register
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Services;

import com.example.appfilme.Entities.User;
import com.example.appfilme.Repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RegisterService {

    private final UserRepository userRepository;

    public RegisterService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Register a new user
    public boolean registerUser(String name, String email, String password) {
        // Check if the email already exists
        Optional<User> existingUser = userRepository.findByEmail(email);
        if (existingUser.isPresent()) {
            return false; // Email already exists
        }

        // Insert the new user into the database using the native query
        userRepository.insertUser(name, email, password);
        return true; // Registration successful
    }

}

/** Clasa pentru Service de Utilizatori
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Services;

import com.example.appfilme.Entities.User;
import com.example.appfilme.Repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> getByEmail(String email){
        return userRepository.findByEmail(email);
    }
    public List<User> getAllUsers() {
        return userRepository.findAllUsers();
    }
    public void deleteUserById(int id) {
        userRepository.deleteById(id);
    }

    public List<Map<String, Object>> getFilmsReviewedByUser(int id) {
        return userRepository.findFilmsReviewedByUser(id);
    }
}

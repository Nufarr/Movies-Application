/** Clasa pentru Service de Directori
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Services;

import com.example.appfilme.Entities.Director;
import com.example.appfilme.Repositories.DirectorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class DirectorService {
    private final DirectorRepository directorRepository;

    public DirectorService(DirectorRepository directorRepository) {
        this.directorRepository = directorRepository;
    }

    public List<Map<String, Object>> getFilmsByDirectorId(int directorId) {
        return directorRepository.findFilmsByDirectorId(directorId);
    }

    public Director getDirectorById(int id) {
        return directorRepository.findDirectorById(id);
    }

    public List<Director> getAllDirectors() {
        return directorRepository.getAllDirectors();
    }

    public void saveDirector(String lastName, String firstDate, LocalDate birthDate, char gender, String nationality) {
        directorRepository.insertDirector(lastName, firstDate, birthDate, gender, nationality);
    }

    @Transactional
    public void deleteDirector(Integer id) {
        directorRepository.deleteDirector(id);
    }

    public boolean existsById(Integer id) {
        return directorRepository.existsById(id);
    }

}

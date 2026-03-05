/** Clasa pentru Service de Actori
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Services;

import com.example.appfilme.Entities.Actor;
import com.example.appfilme.Repositories.ActorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
public class ActorService {
    private final ActorRepository actorRepository;

    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    public List<Actor> getAllActors(){
        return actorRepository.findAllActors();
    }

    public Actor getActorById(int id){
        return actorRepository.findActor(id);
    }

   // public List<String> getFilmsByActorId(int id){ return actorRepository.findFilmsByIdActor(id);}

    public List<Map<String, Object>> getFilmsByActorId(int actorId) {
        return actorRepository.findFilmsByActorId(actorId);
    }

    public void saveActor(String lastName, String firstDate, LocalDate birthDate, char gender, String nationality) {
        actorRepository.insertActor(lastName, firstDate, birthDate, gender, nationality);
    }

    @Transactional
    public void deleteActor(Integer id) {
        actorRepository.deleteActor(id);
    }

    public boolean existsById(Integer id) {
        return actorRepository.existsById(id);
    }

}

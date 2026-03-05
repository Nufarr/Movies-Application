/** Clasa pentru Service de Genuri
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Services;

import com.example.appfilme.Entities.Gen;
import com.example.appfilme.Repositories.GenRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GenService {
    private final GenRepository genRepository;

    public GenService(GenRepository genRepository) {
        this.genRepository = genRepository;
    }

    public List<Gen> getAllGens() {
        return genRepository.findAllGens();
    }

    public Gen getGenById(int id) { return genRepository.findGenById(id); }

    public List<Map<String, Object>> getFilmsByGen(int id){
        return genRepository.findFilmsByGenId(id);
    }
}

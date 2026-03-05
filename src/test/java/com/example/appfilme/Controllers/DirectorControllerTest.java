/** Test pentru Controller-ul de Director
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Entities.Director;
import com.example.appfilme.Services.DirectorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class DirectorControllerTest {

    @Mock
    private DirectorService directorService;

    @Mock
    private Model model;

    @InjectMocks
    private DirectorController directorController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // Test 1: Extrage toti regizorii cu succes
    @Test
    public void testGetAllDirectors() {
        Director director = new Director();
        director.setLastName("Nolan");
        when(directorService.getAllDirectors()).thenReturn(List.of(director));

        String viewName = directorController.getAllDirectors(model);

        assertEquals("director-list", viewName);
        verify(model).addAttribute(eq("directors"), anyList());
    }

    // Test 2: Extragerea unui regizor dupa ID (caz finalizat cu succes)
    @Test
    public void testGetDirectorById() {
        Director director = new Director();
        director.setIdDirector(1);
        director.setGender('M');
        director.setLastName("Spielberg");
        when(directorService.getDirectorById(1)).thenReturn(director);

        String viewName = directorController.getActor(1, model);
        assertEquals("director-details", viewName);
        verify(model).addAttribute(eq("director"), any(Director.class));
        verify(model).addAttribute(eq("gender"), eq("Masculin"));
    }

    // Test 3: Extragerea unui regizor dupa ID care nu are filme
    @Test
    public void testGetDirectorByIdNoFilms() {
        Director director = new Director();
        director.setIdDirector(1);
        director.setGender('F');
        when(directorService.getDirectorById(1)).thenReturn(director);
        when(directorService.getFilmsByDirectorId(1)).thenReturn(List.of());

        String viewName = directorController.getActor(1, model);

        assertEquals("director-details", viewName);
        verify(model).addAttribute(eq("films"), anyList());
        verify(model).addAttribute(eq("gender"), eq("Feminin"));
    }

    // Test 4: Extragerea tuturor regizorilor pentru un apel API
    @Test
    public void testGetAllDirectorsApi() {
        Director director = new Director();
        director.setLastName("Cameron");
        when(directorService.getAllDirectors()).thenReturn(List.of(director));

        List<Director> result = directorController.getAllDirectorsApi();
        assertEquals(1, result.size());
        assertEquals("Cameron", result.get(0).getLastName());
    }

    // Test 5: Extragerea unui regizor dupa ID pentru un apel API
    @Test
    public void testGetDirectorByIdApi() {
        Director director = new Director();
        director.setIdDirector(1);
        director.setLastName("Scott");
        when(directorService.getDirectorById(1)).thenReturn(director);

        Director result = directorController.getDirectorById(1);
        assertNotNull(result);
        assertEquals("Scott", result.getLastName());
    }

    // Test 6: Extragerea tuturor filmelor dupa ID-ul regizorului pentru un apel API
    @Test
    public void testGetFilmsByDirectorIdApi() {
        Map<String, Object> film = Map.of("title", "Blade Runner");
        when(directorService.getFilmsByDirectorId(1)).thenReturn(List.of(film));

        List<Map<String, Object>> result = directorController.getFilms(1);
        assertEquals(1, result.size());
        assertEquals("Blade Runner", result.get(0).get("title"));
    }

    // Test 7: Extragerea unui regizor dupa ID cand acesta nu poate fi gasit in baza de date
    @Test
    public void testGetDirectorByIdNotFound() {
        when(directorService.getDirectorById(1)).thenReturn(null);

        String viewName = directorController.getActor(1, model);
        assertEquals("director-details", viewName);
        verify(model).addAttribute(eq("director"), isNull());
    }
}


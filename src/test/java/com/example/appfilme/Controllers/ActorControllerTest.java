/** Test pentru Controller-ul de GenFilm
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Entities.Actor;
import com.example.appfilme.Services.ActorService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class ActorControllerTest {

    @Mock
    private ActorService actorService;

    @Mock
    private Model model;

    @InjectMocks
    private ActorController actorController;

    public ActorControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllActors() {
        Actor actor = new Actor();
        actor.setLastName("Smith");
        when(actorService.getAllActors()).thenReturn(List.of(actor));

        String viewName = actorController.getAllActors(model);
        assertEquals("actors-list", viewName);
        verify(model).addAttribute(eq("actors"), anyList());
    }

    @Test
    public void testGetActorById() {
        Actor actor = new Actor();
        actor.setIdActor(1);
        actor.setGender('M');
        when(actorService.getActorById(1)).thenReturn(actor);

        String viewName = actorController.getActor(1, model);
        assertEquals("actors-details", viewName);
        verify(model).addAttribute(eq("actor"), any(Actor.class));
        verify(model).addAttribute(eq("gender"), eq("Masculin"));
    }

    @Test
    public void testGetFilmsApi() {
        when(actorService.getFilmsByActorId(1)).thenReturn(List.of());

        List result = actorController.getFilms(1);
        assertTrue(result.isEmpty());
        verify(actorService, times(1)).getFilmsByActorId(1);
    }
}

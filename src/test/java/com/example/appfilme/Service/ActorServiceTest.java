/** Test pentru Service-ul de Actor
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Service;

import com.example.appfilme.Entities.Actor;
import com.example.appfilme.Repositories.ActorRepository;
import com.example.appfilme.Services.ActorService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class ActorServiceTest {

    @Mock
    private ActorRepository actorRepository;

    @InjectMocks
    private ActorService actorService;

    public ActorServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllActors() {
        Actor actor = new Actor();
        actor.setLastName("Smith");
        when(actorRepository.findAllActors()).thenReturn(List.of(actor));

        List<Actor> result = actorService.getAllActors();
        assertEquals(1, result.size());
        assertEquals("Smith", result.get(0).getLastName());
    }

    @Test
    public void testGetActorById() {
        Actor actor = new Actor();
        actor.setIdActor(1);
        when(actorRepository.findActor(1)).thenReturn(actor);

        Actor result = actorService.getActorById(1);
        assertEquals(1, result.getIdActor());
    }

    @Test
    public void testSaveActor() {
        doNothing().when(actorRepository).insertActor(anyString(), anyString(), any(LocalDate.class), anyChar(), anyString());
        actorService.saveActor("Smith", "John", LocalDate.of(1980, 1, 1), 'M', "American");
        verify(actorRepository, times(1)).insertActor(anyString(), anyString(), any(LocalDate.class), anyChar(), anyString());
    }

    @Test
    public void testDeleteActor() {
        doNothing().when(actorRepository).deleteActor(anyInt());
        actorService.deleteActor(1);
        verify(actorRepository, times(1)).deleteActor(1);
    }
}

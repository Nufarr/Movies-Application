/** Test pentru Controller-ul de Admin
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Entities.User;
import com.example.appfilme.Services.ActorService;
import com.example.appfilme.Services.DirectorService;
import com.example.appfilme.Services.FilmService;
import com.example.appfilme.Services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AdminControllerTest {

    @Mock
    private FilmService filmService;

    @Mock
    private ActorService actorService;

    @Mock
    private UserService userService;

    @Mock
    private DirectorService directorService;

    @InjectMocks
    private AdminController adminController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // Test 1: Adaugarea unui film ce poate fi modificat doar cu rol de admin
    @Test
    public void testAddFilmWithAdminAccess() {
        User admin = new User();
        admin.setRole("ADMIN");
        when(userService.getByEmail("admin@example.com")).thenReturn(Optional.of(admin));

        String result = adminController.addFilm("Inception", LocalDate.of(2010, 7, 16), 160000000, "A mind-bending thriller", "admin@example.com");

        assertTrue(result.contains("Film added successfully!"));
        verify(filmService, times(1)).saveFilm(anyString(), any(LocalDate.class), anyInt(), anyString());
    }

    // Test 2: Adaugarea unui film ce poate fi modificat si fara rol de admin
    @Test
    public void testAddFilmWithoutAdminAccess() {
        when(userService.getByEmail("user@example.com")).thenReturn(Optional.empty());

        String result = adminController.addFilm("Inception", LocalDate.of(2010, 7, 16), 160000000, "A mind-bending thriller", "user@example.com");

        assertTrue(result.contains("Access denied"));
        verify(filmService, never()).saveFilm(anyString(), any(LocalDate.class), anyInt(), anyString());
    }

    // Test 3: Stergerea unui film ce poate fi modificat doar cu rol de admin
    @Test
    public void testDeleteFilmWithAdminAccess() {
        User admin = new User();
        admin.setRole("ADMIN");
        when(userService.getByEmail("admin@example.com")).thenReturn(Optional.of(admin));
        when(filmService.existsById(1)).thenReturn(true);

        String result = adminController.deleteFilm(1, "admin@example.com");

        assertTrue(result.contains("Film deleted successfully!"));
        verify(filmService, times(1)).deleteFilm(1);
    }

    // Test 4: Adaugarea unui film ce poate fi modificat si fara rol de admin
    @Test
    public void testDeleteFilmWithoutAdminAccess() {
        when(userService.getByEmail("user@example.com")).thenReturn(Optional.empty());

        String result = adminController.deleteFilm(1, "user@example.com");

        assertTrue(result.contains("Access denied"));
        verify(filmService, never()).deleteFilm(anyInt());
    }

    // Test 5: Adaugarea unui actor ce poate fi modificat doar cu rol de admin
    @Test
    public void testAddActorWithAdminAccess() {
        User admin = new User();
        admin.setRole("ADMIN");
        when(userService.getByEmail("admin@example.com")).thenReturn(Optional.of(admin));

        String result = adminController.addActor("Smith", "John", LocalDate.of(1985, 5, 20), 'M', "American", "admin@example.com");

        assertTrue(result.contains("Actor added successfully!"));
        verify(actorService, times(1)).saveActor(anyString(), anyString(), any(LocalDate.class), anyChar(), anyString());
    }

    // Test 6: Adaugarea unui regizor ce poate fi modificat doar cu rol de admin
    @Test
    public void testAddDirectorWithAdminAccess() {
        User admin = new User();
        admin.setRole("ADMIN");
        when(userService.getByEmail("admin@example.com")).thenReturn(Optional.of(admin));

        String result = adminController.addDirector("Nolan", "Christopher", LocalDate.of(1970, 7, 30), 'M', "British", "admin@example.com");

        assertTrue(result.contains("Director added successfully!"));
        verify(directorService, times(1)).saveDirector(anyString(), anyString(), any(LocalDate.class), anyChar(), anyString());
    }

    // Test 7: Stergerea unui regizor ce poate fi modificat doar cu rol de admin
    @Test
    public void testDeleteDirectorWithAdminAccess() {
        User admin = new User();
        admin.setRole("ADMIN");
        when(userService.getByEmail("admin@example.com")).thenReturn(Optional.of(admin));
        when(directorService.existsById(1)).thenReturn(true);

        String result = adminController.deleteDirector(1, "admin@example.com");

        assertTrue(result.contains("Director deleted successfully!"));
        verify(directorService, times(1)).deleteDirector(1);
    }

    // Test 8: Stergerea unui regizor cand ID-ul acestuia nu exista
    @Test
    public void testDeleteDirectorNonExistent() {
        User admin = new User();
        admin.setRole("ADMIN");
        when(userService.getByEmail("admin@example.com")).thenReturn(Optional.of(admin));
        when(directorService.existsById(1)).thenReturn(false);

        String result = adminController.deleteDirector(1, "admin@example.com");

        assertTrue(result.contains("Error: Director with ID"));
        verify(directorService, never()).deleteDirector(1);
    }

    // Test 9: Utilizator non-admin incercand sa stearga un regizor
    @Test
    public void testDeleteDirectorWithoutAdminAccess() {
        when(userService.getByEmail("user@example.com")).thenReturn(Optional.empty());

        String result = adminController.deleteDirector(1, "user@example.com");

        assertTrue(result.contains("Access denied"));
        verify(directorService, never()).deleteDirector(anyInt());
    }

    // Test 10: Email-ul de admin nu a fost gasit
    @Test
    public void testAdminEmailNotFound() {
        when(userService.getByEmail("unknown@example.com")).thenReturn(Optional.empty());

        String result = adminController.deleteFilm(1, "unknown@example.com");

        assertTrue(result.contains("Access denied"));
        verify(filmService, never()).deleteFilm(anyInt());
    }
}


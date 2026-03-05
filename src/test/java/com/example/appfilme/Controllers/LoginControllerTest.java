/** Test pentru Controller-ul de Login
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Entities.User;
import com.example.appfilme.Services.LoginService;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LoginControllerTest {

    @Mock
    private LoginService loginService;

    @Mock
    private HttpSession session;

    @Mock
    private Model model;

    @InjectMocks
    private LoginController loginController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // Test 1: Afiseaza pagina de autentificare cand utilizator nu este autentificat
    @Test
    public void testShowLoginPage_NotLoggedIn() {
        when(session.getAttribute("user")).thenReturn(null);

        String viewName = loginController.showLoginPage(session, model);
        assertEquals("login", viewName);
    }

    // Test 2: Redirectioneaza utilizatorul catre pagina principala cand acesta este deja autentificat
    @Test
    public void testShowLoginPage_AlreadyLoggedIn() {
        User mockUser = new User();
        when(session.getAttribute("user")).thenReturn(mockUser);

        String viewName = loginController.showLoginPage(session, model);
        assertEquals("redirect:/", viewName);
    }

    // Test 3: Incercare de autentificare reusita
    @Test
    public void testSuccessfulLogin() {
        User mockUser = new User();
        mockUser.setEmail("test@example.com");

        when(loginService.authenticateUser("test@example.com", "password123"))
                .thenReturn(Optional.of(mockUser));

        String viewName = loginController.login("test@example.com", "password123", model, session);

        assertEquals("redirect:/", viewName);
        verify(session).setAttribute("user", mockUser);
    }

    // Test 4: Incercare de autentificare nereusita
    @Test
    public void testUnsuccessfulLogin() {
        when(loginService.authenticateUser("invalid@example.com", "wrongpass"))
                .thenReturn(Optional.empty());

        String viewName = loginController.login("invalid@example.com", "wrongpass", model, session);

        assertEquals("login", viewName);
        verify(model).addAttribute("error", "Invalid credentials");
    }

    // Test 5: Invalidarea unei actiuni de deconectare
    @Test
    public void testLogout() {
        String viewName = loginController.logout(session);

        verify(session, times(1)).invalidate();
        assertEquals("redirect:/login", viewName);
    }

    // Test 6: Incercari de autentificare multiple
    @Test
    public void testMultipleLoginAttempts() {
        when(loginService.authenticateUser(anyString(), anyString()))
                .thenReturn(Optional.empty());

        String viewName = loginController.login("user@example.com", "password", model, session);
        verify(model).addAttribute(eq("error"), eq("Invalid credentials"));

        viewName = loginController.login("user@example.com", "password", model, session);
        verify(model, times(2)).addAttribute(eq("error"), eq("Invalid credentials"));
    }
}

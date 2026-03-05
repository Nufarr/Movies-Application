/** Test pentru Controller-ul de Register
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Controllers;

import com.example.appfilme.Services.RegisterService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RegisterControllerTest {

    @Mock
    private RegisterService registerService;

    @Mock
    private Model model;

    @InjectMocks
    private RegisterController registerController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // Test 1: Afisarea paginii de inregistrare
    @Test
    public void testShowRegisterPage() {
        String viewName = registerController.showRegisterPage();
        assertEquals("register", viewName);
    }

    // Test 2: Inregistrare reusita
    @Test
    public void testSuccessfulRegistration() {
        when(registerService.registerUser("John Doe", "john@example.com", "Password1!"))
                .thenReturn(true);

        String viewName = registerController.register("John Doe", "john@example.com", "Password1!", model);

        assertEquals("redirect:/login", viewName);
        verify(registerService, times(1)).registerUser(anyString(), anyString(), anyString());
    }

    // Test 3: Inregistrare utilizand un email deja existent in baza de date
    @Test
    public void testRegistrationWithExistingEmail() {
        when(registerService.registerUser("John Doe", "john@example.com", "Password1!"))
                .thenReturn(false);

        String viewName = registerController.register("John Doe", "john@example.com", "Password1!", model);

        assertEquals("register", viewName);
        verify(model).addAttribute("error", "Email already exists. Please choose a different one.");
    }

    // Test 4: Parola prea scurta
    @Test
    public void testPasswordTooShort() {
        String viewName = registerController.register("John Doe", "john@example.com", "Short1!", model);

        assertEquals("register", viewName);
        verify(model).addAttribute("error", "Parola trebuie sa contina cel putin 8 caractere.");
    }

    // Test 5: Parola fara o majuscula
    @Test
    public void testPasswordMissingUppercase() {
        String viewName = registerController.register("John Doe", "john@example.com", "password1!", model);

        assertEquals("register", viewName);
        verify(model).addAttribute("error", "Parola trebuie sa contina cel putin o litera mare.");
    }

    // Test 6: Parola fara litere mici
    @Test
    public void testPasswordMissingLowercase() {
        String viewName = registerController.register("John Doe", "john@example.com", "PASSWORD1!", model);

        assertEquals("register", viewName);
        verify(model).addAttribute("error", "Parola trebuie sa contina cel putin o litera mire.");
    }

    // Test 7: Parola fara cifre
    @Test
    public void testPasswordMissingDigit() {
        String viewName = registerController.register("John Doe", "john@example.com", "Password!", model);

        assertEquals("register", viewName);
        verify(model).addAttribute("error", "Parola trebuie sa contina cel putin o cifra");
    }

    // Test 8: Parola fara caracter special
    @Test
    public void testPasswordMissingSpecialCharacter() {
        String viewName = registerController.register("John Doe", "john@example.com", "Password1", model);

        assertEquals("register", viewName);
        verify(model).addAttribute("error", "Parola trebuie sa contina cel putin un caracter special");
    }

    // Test 9: Parola valida dar inregistrarea esueaza (emailul deja exista in baza de date)
    @Test
    public void testValidPasswordButEmailExists() {
        when(registerService.registerUser("John Doe", "john@example.com", "Password1!"))
                .thenReturn(false);

        String viewName = registerController.register("John Doe", "john@example.com", "Password1!", model);

        assertEquals("register", viewName);
        verify(model).addAttribute("error", "Email already exists. Please choose a different one.");
    }

    // Test 10: Parola este valida si inregistrarea a avut loc
    @Test
    public void testValidPasswordAndRegistrationSuccess() {
        when(registerService.registerUser("John Doe", "john@example.com", "Password1!"))
                .thenReturn(true);

        String viewName = registerController.register("John Doe", "john@example.com", "Password1!", model);

        assertEquals("redirect:/login", viewName);
        verify(registerService, times(1)).registerUser("John Doe", "john@example.com", "Password1!");
    }
}

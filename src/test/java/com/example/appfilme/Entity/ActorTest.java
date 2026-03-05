/** Test pentru Entity-ul de Actor
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entity;

import com.example.appfilme.Entities.Actor;
import com.example.appfilme.Entities.Distributie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ActorTest {

    private Actor actor;

    @BeforeEach
    public void setUp() {
        actor = new Actor();
    }

    // Test 1: Setarea si obtinerea ID-ului
    @Test
    public void testSetAndGetIdActor() {
        actor.setIdActor(1);
        assertEquals(1, actor.getIdActor());
    }

    // Test 2: Setarea si obtinerea numelui
    @Test
    public void testSetAndGetLastName() {
        actor.setLastName("Smith");
        assertEquals("Smith", actor.getLastName());
    }

    // Test 3: Setarea si obtinerea prenumelui
    @Test
    public void testSetAndGetFirstName() {
        actor.setFirstName("John");
        assertEquals("John", actor.getFirstName());
    }

    // Test 4: Setarea si obtinerea datei de nastere
    @Test
    public void testSetAndGetBirthDate() {
        LocalDate birthDate = LocalDate.of(1985, 5, 15);
        actor.setBirthDate(birthDate);
        assertEquals(birthDate, actor.getBirthDate());
    }

    // Test 5: Setarea si obtinerea sexului
    @Test
    public void testSetAndGetGender() {
        actor.setGender('M');
        assertEquals('M', actor.getGender());
    }

    // Test 6: Setarea si obtinerea nationalitatii
    @Test
    public void testSetAndGetNationality() {
        actor.setNationality("American");
        assertEquals("American", actor.getNationality());
    }

    // Test 7: Setarea si obtinerea listei de distributie
    @Test
    public void testSetAndGetDistributie() {
        Distributie role = new Distributie();
        List<Distributie> roles = new ArrayList<>();
        roles.add(role);

        actor.setDistributie(roles);
        assertEquals(1, actor.getDistributie().size());
    }

    // Test 8: Initializarea colectiei implicite
    @Test
    public void testDefaultCollectionInitialization() {
        assertNotNull(actor.getDistributie());
        assertTrue(actor.getDistributie().isEmpty());
    }

    // Test 9: Adaugarea in mod direct a unui element in lista
    @Test
    public void testAddElementToDistributieList() {
        Distributie role = new Distributie();
        actor.getDistributie().add(role);

        assertEquals(1, actor.getDistributie().size());
    }
}


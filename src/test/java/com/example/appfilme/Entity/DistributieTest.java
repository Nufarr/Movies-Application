/** Test pentru Entity-ul de Distributie
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Entity;

import com.example.appfilme.Entities.Actor;
import com.example.appfilme.Entities.Distributie;
import com.example.appfilme.Entities.DistributiePK;
import com.example.appfilme.Entities.Film;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DistributieTest {

    private Distributie distributie;
    private Film film;
    private Actor actor;
    private DistributiePK distributiePK;

    @BeforeEach
    public void setUp() {
        distributie = new Distributie();
        film = new Film();
        actor = new Actor();
        distributiePK = new DistributiePK();

        film.setIdFilm(1);
        actor.setIdActor(2);
        distributiePK.setIdFilm(1);
        distributiePK.setIdActor(2);
    }

    // Test 1: Testarea constructor-ului implicit
    @Test
    public void testDefaultConstructor() {
        Distributie emptyDistributie = new Distributie();
        assertNull(emptyDistributie.getFilm());
        assertNull(emptyDistributie.getActor());
    }

    // Test 2: Testarea constructor-ului cu parametrii
    @Test
    public void testParameterizedConstructor() {
        Distributie distributie = new Distributie(film, actor);
        assertEquals(film, distributie.getFilm());
        assertEquals(actor, distributie.getActor());
    }

    // Test 3: Setarea si obtinerea cheii compuse
    @Test
    public void testSetAndGetId() {
        distributie.setId(distributiePK);
        assertEquals(distributiePK, distributie.getId());
    }

    // Test 4: Setarea si obtinerea filmului
    @Test
    public void testSetAndGetFilm() {
        distributie.setFilm(film);
        assertEquals(film, distributie.getFilm());
    }

    // Test 5: Setarea si obtinerea actorului
    @Test
    public void testSetAndGetActor() {
        distributie.setActor(actor);
        assertEquals(actor, distributie.getActor());
    }

    // Test 6: Verificarea relatiei bidirectionale (optional)
    @Test
    public void testBidirectionalRelationship() {
        distributie.setFilm(film);
        distributie.setActor(actor);
        distributie.setId(distributiePK);

        assertEquals(1, distributie.getId().getIdFilm());
        assertEquals(2, distributie.getId().getIdActor());
    }

    // Test 7: Verificarea daca filmul si actorul nu sunt setati
    @Test
    public void testFilmAndActorNotSet() {
        Distributie distributie = new Distributie();
        assertNull(distributie.getFilm());
        assertNull(distributie.getActor());
    }
}


/** Clasa pentru Repository de utilizatori
 * @author Paraschiv Andreea-Alina
 * @version 12 Ianuarie 2025
 */
package com.example.appfilme.Repositories;

import com.example.appfilme.Entities.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    //Selecteaza toate informatiile despre utilizator
    @Query(value = "SELECT * FROM utilizator", nativeQuery = true)
    List<User> findAllUsers();

    //Selecteaza utilizatorul cu o adresa si o parola data
    @Query(value = "SELECT * FROM utilizator " +
            "WHERE adresaemail = :email AND parola = :password", nativeQuery = true)
    Optional<User> findByEmailAndPassword(String email, String password);

    //Selecteaza utilizatorul cu o adresa data
    @Query(value = "SELECT * FROM utilizator " +
            "WHERE adresaemail = :email", nativeQuery = true)
    Optional<User> findByEmail(String email);

    // Creeaza un utilizator nou
    @Modifying
    @Transactional
    @Query(value = "INSERT INTO utilizator (nume, adresaemail, parola) VALUES (:name, :email, :password)", nativeQuery = true)
    void insertUser(String name, String email, String password);

    // Sterge un utilizator
    @Modifying
    @Query(value = "DELETE FROM utilizator " +
            "WHERE id_utilizator = :userId AND id_utilizator = :userId", nativeQuery = true)
    void deleteUserById(@Param("userId") Integer userId);

    // Cauta toate filmele la care a dat review un user
    @Query(value = """
    SELECT f.id_film AS filmId, f.denumire AS filmName, r.scor AS rating, r.descriere AS review
    FROM film f
    JOIN review r ON f.id_film = r.id_film
    WHERE r.id_utilizator = :userId
    """, nativeQuery = true)
    List<Map<String, Object>> findFilmsReviewedByUser(@Param("userId") int userId);
}

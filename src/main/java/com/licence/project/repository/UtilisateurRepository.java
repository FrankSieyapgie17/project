package com.licence.project.repository;

import com.licence.project.models.Roles;
import com.licence.project.models.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Optional<Utilisateur> findByNom(String name);
    Optional<Utilisateur> findByEmail(String email);
    Optional<Utilisateur> findByLogin(String login);

    @Query("select r from Roles r join r.utilisateurs u where u.id = :id")
    List<Roles> findAllRolesOfUser(@Param("id") Long id);

    @Query("SELECT u FROM Utilisateur u LEFT JOIN FETCH u.roles WHERE u.id = :userId")
    Optional<Utilisateur> findUtilisateurWithRoles(@Param("userId") Long userId);

}

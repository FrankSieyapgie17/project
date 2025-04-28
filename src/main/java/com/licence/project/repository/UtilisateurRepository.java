package com.licence.project.repository;

import com.licence.project.models.Roles;
import com.licence.project.models.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Optional<Utilisateur> findByNom(String name);
    Optional<Utilisateur> findByEmail(String email);
    Utilisateur findByRoles(Roles roles);
}

package com.licence.project.repository;

import com.licence.project.models.Client;
import com.licence.project.models.Fournisseur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FournisseurRepository extends JpaRepository<Fournisseur, Long> {

    Optional<Fournisseur> findFournisseurByNomFour(String nom);
    Optional<Fournisseur> findFournisseurByEmail(String email);

}

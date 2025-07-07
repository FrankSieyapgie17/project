package com.licence.project.repository;

import com.licence.project.models.Fournisseur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface FournisseurRepository extends JpaRepository<Fournisseur, Long>, JpaSpecificationExecutor<Fournisseur> {

    Optional<Fournisseur> findFournisseurByNomFour(String nom);
    Optional<Fournisseur> findFournisseurByEmail(String email);


}

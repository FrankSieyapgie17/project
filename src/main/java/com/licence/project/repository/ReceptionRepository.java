package com.licence.project.repository;

import com.licence.project.models.Reception;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReceptionRepository extends JpaRepository<Reception, Long> {

    @Query("SELECT r FROM Reception r WHERE r.fournisseur.id = :idFournisseur")
    List<Reception> findReceptionsByFournisseurId(@Param("idFournisseur") Long idFournisseur);

}

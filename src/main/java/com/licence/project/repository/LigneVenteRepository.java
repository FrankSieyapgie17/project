package com.licence.project.repository;

import com.licence.project.models.LigneVente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LigneVenteRepository extends JpaRepository<LigneVente, Long> {

    @Query("SELECT lv FROM LigneVente lv WHERE lv.vente.id = :venteId")
    List<LigneVente> findAllByVenteId(@Param("venteId") Long venteId);

}

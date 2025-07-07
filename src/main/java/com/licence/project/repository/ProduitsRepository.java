package com.licence.project.repository;

import com.licence.project.models.Produits;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProduitsRepository extends JpaRepository<Produits, Long>, JpaSpecificationExecutor<Produits> {
    Optional<Produits> findProduitsByCode(String code);

    @Query("select p from Produits p JOIN p.categorie c where c.id = :idCat")
    List<Produits> findAllParCategorie(@Param("idCat") Long idCat);

    @Query("SELECT p FROM Produits p WHERE p.marque.nomMarque = :nomMarque")
    List<Produits> findAllByNomMarque(@Param("nomMarque") String nomMarque);

}

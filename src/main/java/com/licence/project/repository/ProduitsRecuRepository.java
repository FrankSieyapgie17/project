package com.licence.project.repository;

import com.licence.project.models.Produits;
import com.licence.project.models.ProduitsRecu;
import com.licence.project.models.Reception;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProduitsRecuRepository extends JpaRepository<ProduitsRecu,Long> {

    @Query("SELECT pr FROM ProduitsRecu pr JOIN FETCH pr.produits WHERE pr.id = :idProd")
    List<ProduitsRecu> findAllPrduitsById(@Param("idProd") Long idProd);

    Optional<ProduitsRecu> findByProduitsAndReception(Produits prod, Reception recept);

    @Query("SELECT COUNT(pr) > 0 FROM ProduitsRecu pr WHERE pr.reception.id = :idReception AND pr.produits.id = :idProduit")
    boolean existsByReceptionAndProduit(@Param("idReception") Long idReception, @Param("idProduit") Long idProduit);

    @Query("SELECT pr FROM ProduitsRecu pr WHERE pr.reception.id = :idReception")
    List<ProduitsRecu> findByReceptionId(@Param("idReception") Long idReception);
}

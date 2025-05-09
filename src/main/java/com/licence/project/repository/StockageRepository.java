package com.licence.project.repository;

import com.licence.project.models.Stockage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Optional;

public interface StockageRepository extends JpaRepository<Stockage, Long> {

    @Query("select sum(s.quantite) from Stockage s where s.produits.id = :idProd")
    BigInteger stockProduits(@Param("idProd") Long idProd);
    Optional<Stockage> findByQuantite(Integer quantite);
}

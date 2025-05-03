package com.licence.project.repository;

import com.licence.project.models.Produits;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProduitsRepository extends JpaRepository<Produits, Long> {
    Optional<Produits> findProduitsByCode(String code);

    List<Produits> findAllByCategorieId(Long idCat);

}

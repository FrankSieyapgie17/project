package com.licence.project.repository;

import com.licence.project.models.Stockage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StockageRepository extends JpaRepository<Stockage, Long> {

    Optional<Stockage> findByQuantite(Integer quantite);
}

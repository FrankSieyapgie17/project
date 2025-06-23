package com.licence.project.repository;

import com.licence.project.models.Marque;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MarqueRepository extends JpaRepository<Marque, Long> {

    Optional<Marque> findByNomMarque(String nomMarque);
}

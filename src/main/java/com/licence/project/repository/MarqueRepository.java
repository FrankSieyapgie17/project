package com.licence.project.repository;

import com.licence.project.models.Marque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface MarqueRepository extends JpaRepository<Marque, Long>, JpaSpecificationExecutor<Marque> {

    Optional<Marque> findByNomMarque(String nomMarque);
}

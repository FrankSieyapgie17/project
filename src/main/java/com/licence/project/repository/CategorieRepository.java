package com.licence.project.repository;

import com.licence.project.dto.CategorieDto;
import com.licence.project.models.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {
    @Query("SELECT c FROM Categorie c WHERE LOWER(c.nomCat) LIKE LOWER(CONCAT('%', :nom, '%'))")
    List<Categorie> findByNomCat(@Param("nom") String nom);

    @Query("select c from Categorie c where LOWER(c.agent) LIKE LOWER(CONCAT('%', :agent, '%'))")
    List<Categorie> findByAgent(String agent);
}

package com.licence.project.repository;

import com.licence.project.models.enumeration.StatutVente;
import com.licence.project.models.Vente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface VenteRepository extends JpaRepository<Vente, Long>, JpaSpecificationExecutor<Vente> {

    List<Vente> findAllByStatut(StatutVente statutVente);

    Optional<Vente> findByDateVente(LocalDateTime date);

    Optional<Vente> findById(Long id);

    @Query("select c from Vente c JOIN c.ligneVentes l where l.id = : idLigVente ")
    List<Vente> findAllByLigneVentes(@Param("idLigVente") Long idLigVente);

    @Query("SELECT v FROM Vente v LEFT JOIN FETCH v.ligneVentes lv LEFT JOIN FETCH v.client WHERE v.id = :id")
    Optional<Vente> findByIdWithDetails(@Param("id") Long id);

    @Query("SELECT v FROM Vente v LEFT JOIN FETCH v.client WHERE v.id = :id")
    Optional<Vente> findByIdWithAllDetails(@Param("id") Long id);
}

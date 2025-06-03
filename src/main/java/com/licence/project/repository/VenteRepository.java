package com.licence.project.repository;

import com.licence.project.models.StatutVente;
import com.licence.project.models.Vente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface VenteRepository extends JpaRepository<Vente, Long> {

    Optional<Vente> findByStatut(StatutVente statutVente);
    Optional<Vente> findByDateVente(LocalDateTime date);
    @Query("select c from Vente c JOIN c.ligneVentes l where l.id = : idLigVente ")
    List<Vente> findAllByLigneVentes(@Param("idLigVente") Long idLigVente);
}

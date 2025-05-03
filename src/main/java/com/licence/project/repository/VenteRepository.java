package com.licence.project.repository;

import com.licence.project.models.StatutVente;
import com.licence.project.models.Vente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface VenteRepository extends JpaRepository<Vente, Long> {

    Optional<Vente> findByStatut(StatutVente statutVente);
    Optional<Vente> findByDateVente(LocalDateTime date);

    List<Vente> findAllByProduitsId(Long idProd);
}

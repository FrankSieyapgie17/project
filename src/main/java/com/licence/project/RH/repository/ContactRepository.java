package com.licence.project.RH.repository;

import com.licence.project.RH.enumeration.StatutContrat;
import com.licence.project.RH.models.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ContactRepository extends JpaRepository<Contrat, Long> {

    List<Contrat> findByEmployeId(Long employeId);
    List<Contrat> findByStatutContrat(StatutContrat statut);
    Optional<Contrat> findByNumeroContrat(String numeroContrat);

    @Query("SELECT c FROM Contrat c WHERE c.employe.id = :employeId AND c.statutContrat = 'ACTIF'")
    Optional<Contrat> findActiveContractByEmployeId(Long employeId);

    @Query("SELECT c FROM Contrat c WHERE c.dateFin <= :date AND c.statutContrat = 'ACTIF'")
    List<Contrat> findExpiringContracts(LocalDate date);

    @Query("SELECT c FROM Contrat c JOIN FETCH c.employe")
    List<Contrat> findAllWithEmploye();
}

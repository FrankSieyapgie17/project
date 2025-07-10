package com.licence.project.RH.repository;

import com.licence.project.RH.enumeration.StatutEmploye;
import com.licence.project.RH.models.Employe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface EmployeRepository extends JpaRepository<Employe,Long> {

    Optional<Employe> findByEmail(String email);
    Optional<Employe> findByNumeroMatricule(String numeroMatricule);
    List<Employe> findByStatut(StatutEmploye statut);

    @Query("SELECT e FROM Employe e WHERE e.statut = 'ACTIF'")
    List<Employe> findActiveEmployees();

//    @Query("SELECT e FROM Employe e JOIN e.contrats c WHERE c.statutContrat = 'ACTIF'")
//    List<Employe> findEmployeesWithActiveContracts();
}

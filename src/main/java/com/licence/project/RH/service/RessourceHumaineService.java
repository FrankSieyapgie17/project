package com.licence.project.RH.service;

import com.licence.project.RH.dto.ContratDto;
import com.licence.project.RH.dto.EmployeDto;
import com.licence.project.RH.enumeration.TypeContrat;
import com.licence.project.RH.models.Contrat;

import java.math.BigDecimal;
import java.util.List;

public interface RessourceHumaineService {

    EmployeDto createEmploye(EmployeDto dto);
    void activateEmployeeWithContract(Long employeId, BigDecimal salaire,
                                             Integer dureeMois, String poste,
                                             TypeContrat typeContrat, String message);

    Contrat renewContract(Long contratId, BigDecimal nouveauSalaire,
                                 Integer nouvelleDuree, String message);
    List<Contrat> getExpiringContracts(int daysAhead);

    void deactivateEmployee(Long employeId, String reason);

    List<EmployeDto> getAllActiveEmployees();

    List<ContratDto> getEmployeeContracts(Long employeId);

    ContratDto getActiveContract(Long employeId);

    String deleteEmploye(Long employeId);

    String UpdateEmploye(EmployeDto employeDto);

    List<EmployeDto> getAllEmploye();

    List<ContratDto> getAllContrat();
}

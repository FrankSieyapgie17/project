package com.licence.project.RH.controller.api;

import com.licence.project.RH.dto.ActivateEmployeeRequest;
import com.licence.project.RH.dto.ContratDto;
import com.licence.project.RH.dto.EmployeDto;
import com.licence.project.RH.dto.RenewContratRequest;
import com.licence.project.RH.enumeration.TypeContrat;
import com.licence.project.RH.models.Contrat;
import com.licence.project.RH.service.RessourceHumaineService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class RessourceHumaineController implements RessoureHumaineApi{

    private final RessourceHumaineService service;

    @Override
    public EmployeDto createEmploye(EmployeDto dto) {
        return service.createEmploye(dto);
    }

    @Override
    public String activateEmployeeWithContract(Long employeId, ActivateEmployeeRequest request) {
        service.activateEmployeeWithContract(employeId ,request.getSalaire(),
                request.getDureeMois(),
                request.getPoste(),
                TypeContrat.valueOf(request.getTypeContrat()),
                request.getMessage()
        );
        return "employé activé avec succès";
    }

    @Override
    public Contrat renewContract(Long contratId, RenewContratRequest request) {
        return service.renewContract(contratId,
                request.getNouveauSalaire(),
                request.getNouveauDuree(),
                request.getMessage());
    }

    @Override
    public List<Contrat> getExpiringContracts(int daysAhead) {
        return service.getExpiringContracts(daysAhead);
    }

    @Override
    public void deactivateEmployee(Long employeId, String reason) {
        service.deactivateEmployee(employeId,  reason);
    }

    @Override
    public List<EmployeDto> getAllActiveEmployees() {
        return service.getAllActiveEmployees();
    }

    @Override
    public List<ContratDto> getEmployeeContracts(Long employeId) {
        return service.getEmployeeContracts(employeId);
    }

    @Override
    public ContratDto getActiveContract(Long employeId) {
        return null;
    }

    @Override
    public String deleteEmploye(Long employeId) {
        return service.deleteEmploye(employeId);
    }

    @Override
    public String UpdateEmploye(EmployeDto employeDto) {
        return service.UpdateEmploye(employeDto);
    }

    @Override
    public List<ContratDto> getAllContrat() {
        return service.getAllContrat();
    }
}

package com.licence.project.RH.controller.api;

import com.licence.project.RH.dto.ActivateEmployeeRequest;
import com.licence.project.RH.dto.ContratDto;
import com.licence.project.RH.dto.EmployeDto;
import com.licence.project.RH.dto.RenewContratRequest;
import com.licence.project.RH.models.Contrat;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;

@Api("ressource")
public interface RessoureHumaineApi {

    @PostMapping(path = APP_ROOT + "/ressource/create")
    EmployeDto createEmploye(@RequestBody EmployeDto dto);

    @PostMapping(path = APP_ROOT + "/ressource/activate/{employeId}")
    String activateEmployeeWithContract(@PathVariable Long employeId, @RequestBody ActivateEmployeeRequest request);

    @PostMapping(APP_ROOT + "/ressource/renewcontrat/{contratId}")
    Contrat renewContract(@PathVariable Long contratId, @RequestBody RenewContratRequest request);

    @GetMapping(APP_ROOT + "/ressource/getExpireContrat")
    List<Contrat> getExpiringContracts(@RequestParam(defaultValue = "30") int daysAhead);

    @PutMapping(APP_ROOT + "/ressource/{employeId}")
    void deactivateEmployee(@PathVariable Long employeId, @RequestBody String reason);

    @GetMapping(APP_ROOT + "/ressource/allACtiveEmploye")
    List<EmployeDto> getAllActiveEmployees();

    @GetMapping(APP_ROOT + "/ressource/getEmployeContrat/{employeId}")
    List<ContratDto> getEmployeeContracts(@PathVariable Long employeId);

    ContratDto getActiveContract(Long employeId);

    @DeleteMapping(APP_ROOT + "/ressource/deleteEmploye/{employeId}")
    String deleteEmploye(@PathVariable Long employeId);

    @PutMapping(APP_ROOT + "/ressource/updateEmploye")
    String UpdateEmploye(@RequestBody EmployeDto employeDto);

    @GetMapping(APP_ROOT + "/ressource/getAllContrat")
    List<ContratDto> getAllContrat();
//    @GetMapping(APP_ROOT + "/ressource/getAllEmploye")
//    List<EmployeDto> getAllEmploye();
}

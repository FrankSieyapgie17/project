package com.licence.project.RH.dto;


import com.licence.project.RH.enumeration.StatutEmploye;
import com.licence.project.dto.RolesDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class EmployeDto {

    private Long id;

    private String nom;

    private String prenom;

    private String email;

    private String telephone;

    private String numeroMatricule;

    private Long roleId;

    private StatutEmploye statut = StatutEmploye.INACTIF;

    private LocalDateTime dateCreation;
    private ContratDto contrat;

    private LocalDateTime dateModification;

    private RolesDto role;
}

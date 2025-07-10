package com.licence.project.RH.dto;

import com.licence.project.RH.enumeration.TypeContrat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ContratDto {

    private Long id;

    private String numeroContrat;

    private BigDecimal salaire;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private Integer dureeMois;

    private Long employeId;

    private TypeContrat typeContrat;

    private Long renouvelleDepuisContratId;

    private LocalDateTime dateCreation;

    private LocalDateTime dateModification;

    private EmployeDto employe;
}

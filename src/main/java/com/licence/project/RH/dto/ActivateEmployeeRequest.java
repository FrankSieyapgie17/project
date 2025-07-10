package com.licence.project.RH.dto;


import lombok.Data;

import java.math.BigDecimal;

@Data
public class ActivateEmployeeRequest {

    private BigDecimal salaire;
    private Integer dureeMois;
    private String poste;
    private String typeContrat;
    private String message;
}

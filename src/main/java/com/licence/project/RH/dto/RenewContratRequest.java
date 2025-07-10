package com.licence.project.RH.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class RenewContratRequest {

    private BigDecimal nouveauSalaire;
    private Integer nouveauDuree;
    private String message;
}

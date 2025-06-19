package com.licence.project.dto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LigneVenteDto {

    private Long id;
    private Integer quantite;
    private Integer prixUnitaire;
    private Integer total;
    private ProduitsDto produitsDto;
}

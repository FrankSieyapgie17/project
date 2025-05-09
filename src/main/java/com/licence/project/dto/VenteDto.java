package com.licence.project.dto;

import com.licence.project.models.StatutVente;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class VenteDto {

    private Long id;
    private Integer prixVente;
    private LocalDateTime dateVente;
    private Integer quantite;
    private StatutVente statut;
    private ProduitsDto produitsDto;
}

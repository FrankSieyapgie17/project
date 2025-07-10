package com.licence.project.dto;


import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class ProduitRecuDto {

    private Long id;
    private LocalDateTime dateRecep;
    private Integer quantite;
    private ProduitsDto produitsDto;
    private ReceptionDto receptionDto;
}

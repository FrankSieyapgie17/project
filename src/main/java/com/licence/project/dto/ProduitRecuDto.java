package com.licence.project.dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProduitRecuDto {

    private Long id;
    private LocalDateTime dateRecep;
    private Integer quantite;
    private ProduitsDto produitsDto;
    private ReceptionDto receptionDto;

}

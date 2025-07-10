package com.licence.project.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class FournisseurRapportDto {

    private String nom;
    private String email;
    private String ville;
    private int totalProduitsRecus;
    private LocalDateTime derniereReception;
    private List<ProduitRecuDto> produitsRecus;
}

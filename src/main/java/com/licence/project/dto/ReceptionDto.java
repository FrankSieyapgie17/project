package com.licence.project.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Data
public class ReceptionDto {
    private Long id;
    private String description;
    private LocalDateTime dateReception;
    private Set<ProduitRecuDto> produitRecuDtos;
    private FournisseurDto fournisseur;

}

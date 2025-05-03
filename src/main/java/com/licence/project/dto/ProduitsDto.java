package com.licence.project.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProduitsDto {
    private Long id;
    private String nom;
    private String code;
    private String description;
    private String marque;
    private Integer prixUnitaire;
    //private String photo;
    private Integer quantite;
    private LocalDateTime dateCreation;
    private LocalDateTime dateDernierMod;

    private CategorieDto categorieDto;


}

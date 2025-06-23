package com.licence.project.dto;

import com.licence.project.models.Marque;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProduitsDto {
    private Long id;
    private String nom;
    private String code;
    private String description;
    private Integer prixUnitaire;
    //private String photo;
    private Integer quantite;
    private Integer quantiteSeuil;
    private boolean actif = false;
    private LocalDateTime dateCreation;
    private LocalDateTime dateDernierMod;
    private Marque marque;
    private CategorieDto categorieDto;
}

package com.licence.project.dto;

import com.licence.project.models.Marque;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProduitsDto {
    private Long id;
    private Long categorieId;
    private Long marqueId;
    private String nom;
    private String code;
    private String description;
    private Integer prixUnitaire;
    private String image;
    private Integer quantite;
    private int prixAchat;
    private String extension;
    private byte[] byteImage;
    private Integer quantiteSeuil;
    private boolean actif = true;
    private LocalDateTime dateCreation;
    private LocalDateTime dateDernierMod;
    private Marque marque;
    private CategorieDto categorieDto;
}

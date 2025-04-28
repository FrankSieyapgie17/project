package com.licence.project.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class FournisseurDto {

    private Long id;
    private String nomFour;
    private String prenom;
    private String email;
    private boolean actif = false;
    private int montant;
    private String adresse;
    private String NumTel;
    private String ville;
    private String contact;
    private Instant dateCreation;
    private Instant dateDerniereMod;
    private ProduitsDto produitsDto;

}

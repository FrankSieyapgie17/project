package com.licence.project.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.Date;

@Data
@Builder
public class ClientDto {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String adresse;
    private String NumTel;
    private String ville;
    private String contact;
    private Instant dateCreation;
    private Instant dateDerniereMod;

    private UtilisateurDto utilisateurDto;
}

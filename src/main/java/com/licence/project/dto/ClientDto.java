package com.licence.project.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDateTime;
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
    private LocalDateTime dateCreation;
    private LocalDateTime dateDerniereMod;

    private UtilisateurDto utilisateurDto;
}

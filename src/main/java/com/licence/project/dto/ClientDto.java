package com.licence.project.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ClientDto {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String adresse;
    private String numTel;
    private String ville;
    private String contact;
    private LocalDateTime dateCreation;
    private LocalDateTime dateDerniereMod;
}

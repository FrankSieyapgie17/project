package com.licence.project.dto;

import com.licence.project.models.Utilisateur;
import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class RolesDto {
    private Long id;
    private String libelle;
    private Set<UtilisateurDto> utilisateurs;
}

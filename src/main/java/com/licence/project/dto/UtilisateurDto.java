package com.licence.project.dto;


import com.licence.project.models.Roles;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
public class UtilisateurDto {

    private Long id;
    private String nom;
    private String login;
    private String email;
    private String password;
    private LocalDateTime dateCreationUtil;

    private Set<RolesDto> roles;
}

package com.licence.project.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Builder
@Data
public class UtilisateurRoleDto {

    UtilisateurDto utilisateurDto;
    Set<RolesDto> roles;
}

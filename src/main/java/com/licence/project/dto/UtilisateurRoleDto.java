package com.licence.project.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UtilisateurRoleDto {

    private UtilisateurDto utilisateurDto;
    private Set<RolesDto> roles;
}

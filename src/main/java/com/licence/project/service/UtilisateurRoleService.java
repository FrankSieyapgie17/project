package com.licence.project.service;

import com.licence.project.dto.UtilisateurRoleDto;


public interface UtilisateurRoleService {
    String addRolesUser(UtilisateurRoleDto utilisateurRoleDto);
    String deleteRolesUser(Long idUser, Long idRole);
    UtilisateurRoleDto listRoleOfUsers(Long idUser);
}

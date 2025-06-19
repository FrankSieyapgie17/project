package com.licence.project.service;

import com.licence.project.dto.RolesDto;
import com.licence.project.dto.UtilisateurRoleDto;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UtilisateurRoleService {
    String addRolesUser(UtilisateurRoleDto utilisateurRoleDto);
    String deleteRolesUser(Long idUser, Long idRole);
    UtilisateurRoleDto listRoleOfUsers(Long idUser);
}

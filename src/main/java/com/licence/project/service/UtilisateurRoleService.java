package com.licence.project.service;

import com.licence.project.dto.UtilisateurRoleDto;
import org.springframework.stereotype.Service;

@Service
public interface UtilisateurRoleService {

    String addRolesUser(UtilisateurRoleDto utilisateurRoleDto);
}

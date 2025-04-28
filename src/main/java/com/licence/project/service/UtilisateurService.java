package com.licence.project.service;

import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.UtilisateurRoleDto;
import com.licence.project.models.Utilisateur;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UtilisateurService {

    List<UtilisateurDto> utilisateurList();
    UtilisateurDto findById(Long id);
    String update(UtilisateurDto utilisateurDto);
    void delete(Long id);
    UtilisateurDto creer(UtilisateurDto utilisateurDto);
    UtilisateurDto findByNom(String name);
    UtilisateurDto findByEmail(String email);

}

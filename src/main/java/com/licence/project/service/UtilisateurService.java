package com.licence.project.service;

import com.licence.project.dto.ChandePasswordDto;
import com.licence.project.dto.UtilisateurDto;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UtilisateurService {

    List<UtilisateurDto> utilisateurList();
    UtilisateurDto findById(Long id);
    String update(UtilisateurDto utilisateurDto);
    void delete(Long id);
    UtilisateurDto creer(UtilisateurDto utilisateurDto);
    UtilisateurDto findByNom(String name);
    UtilisateurDto findByEmail(String email);
    UtilisateurDto findByLogin(String login);
   // UtilisateurDto changeMdp(ChandePasswordDto dto);
    String changePassword(ChandePasswordDto bean);
    String resetPassword(String login);
    UtilisateurDto getCurrentUser();


}

package com.licence.project.controller;

import com.licence.project.controller.Api.UtilisateurApi;
import com.licence.project.dto.ChandePasswordDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.UtilisateurRoleDto;
import com.licence.project.mapper.UtilisateurMapper;
import com.licence.project.service.UtilisateurRoleService;
import com.licence.project.service.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class UtilisateurController implements UtilisateurApi {
    private final UtilisateurService utilisateurService;
    private final UtilisateurRoleService utilisateurRoleService;
    private final UtilisateurMapper utilisateurMapper;
    @Override
    public ResponseEntity<List<UtilisateurDto>> utilisateurList() {
        List<UtilisateurDto> utilisateurs = utilisateurService.utilisateurList();
        return ResponseEntity.ok(utilisateurs);
    }

    @Override
    public UtilisateurDto findByIdUser(Long id) {
        return this.utilisateurService.findById(id);
    }

    @Override
    public String updateUser(UtilisateurDto utilisateurDto) {
        return this.utilisateurService.update(utilisateurDto);
    }

    @Override
    public ResponseEntity<Void> deleteUser(Long id) {
        this.utilisateurService.delete(id);
        return null;
    }

    @Override
    public UtilisateurDto creerUser(UtilisateurDto utilisateurDto) {
        return this.utilisateurService.creer(utilisateurDto);
    }

    @Override
    public UtilisateurDto findByNomUser(String name) {
        return this.utilisateurService.findByNom(name);
    }

    @Override
    public UtilisateurDto findByEmailUser(String email) {
        return this.utilisateurService.findByEmail(email);
    }

    @Override
    public String ajoutRoleUtilisateur(UtilisateurRoleDto utilisateurRoleDto){
        return utilisateurRoleService.addRolesUser(utilisateurRoleDto);
    }

    @Override
    public String deleteRolesUser(Long idUser, Long idRole) {
        return utilisateurRoleService.deleteRolesUser(idUser, idRole);
    }

    @Override
    public String modifierModDePasse(ChandePasswordDto chandePasswordDto) {
        return utilisateurService.changePassword(chandePasswordDto);
    }

    @Override
    public String resetPassword(String login) {
        return utilisateurService.resetPassword(login);
    }

    @Override
    public UtilisateurDto findByLogin(String login) {
        return utilisateurService.findByLogin(login);
    }

    @Override
    public UtilisateurDto getCurrentUser() {
        return utilisateurService.getCurrentUser();
    }

    @Override
    public UtilisateurRoleDto listRoleToUser(Long idUser) {
        return utilisateurRoleService.listRoleOfUsers(idUser);
    }


}

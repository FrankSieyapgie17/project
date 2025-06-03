package com.licence.project.controller;

import com.licence.project.controller.Api.UtilisateurApi;
import com.licence.project.dto.ChandePasswordDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.UtilisateurRoleDto;
import com.licence.project.service.UtilisateurRoleService;
import com.licence.project.service.UtilisateurService;
import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class UtilisateurController implements UtilisateurApi {
    private UtilisateurService utilisateurService;
    private UtilisateurRoleService utilisateurRoleService;
    @Override
    public List<UtilisateurDto> utilisateurList() {
        return this.utilisateurService.utilisateurList();
    }

    @Override
    public UtilisateurDto findById(Long id) {
        return this.utilisateurService.findById(id);
    }

    @Override
    public String update(UtilisateurDto utilisateurDto) {
        return this.utilisateurService.update(utilisateurDto);
    }

    @Override
    public void delete(Long id) {
        this.utilisateurService.delete(id);
    }

    @Override
    public UtilisateurDto creer(UtilisateurDto utilisateurDto) {
        return this.utilisateurService.creer(utilisateurDto);
    }

    @Override
    public UtilisateurDto findByNom(String name) {
        return this.utilisateurService.findByNom(name);
    }

    @Override
    public UtilisateurDto findByEmail(String email) {
        return this.utilisateurService.findByEmail(email);
    }

    @Override
    public String ajoutRoleUtilisateur(UtilisateurRoleDto utilisateurRoleDto){
        return utilisateurRoleService.addRolesUser(utilisateurRoleDto);
    }

    @Override
    public UtilisateurDto modifierModDePasse(ChandePasswordDto chandePasswordDto) {
        return utilisateurService.changeMdp(chandePasswordDto);
    }


}

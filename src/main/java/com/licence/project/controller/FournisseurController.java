package com.licence.project.controller;

import com.licence.project.controller.Api.FournisseurApi;
import com.licence.project.dto.FournisseurDto;
import com.licence.project.service.FournisseurService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class FournisseurController implements FournisseurApi {

    private final FournisseurService fournisseurService;

    @Override
    public List<FournisseurDto> fournisseurList() {
        return fournisseurService.fournisseurList();
    }

    @Override
    public FournisseurDto findByEmail(String email) {
        return fournisseurService.findByEmail(email);
    }

    @Override
    public FournisseurDto findByNom(String nom) {
        return fournisseurService.findByNom(nom);
    }

    @Override
    public String creerFournisseur(FournisseurDto fournisseurDto) {
        return fournisseurService.creerFournisseur(fournisseurDto);
    }

    @Override
    public String updateFournisseur(FournisseurDto fournisseurDto) {
        return fournisseurService.updateFournisseur(fournisseurDto);
    }

    @Override
    public void delete(Long id) {
        fournisseurService.delete(id);
    }

    @Override
    public FournisseurDto obtenirId(Long id) {
        return fournisseurService.obtenirId(id);
    }
}

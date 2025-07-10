package com.licence.project.controller;

import com.licence.project.Criteria.FournisseurCriteria;
import com.licence.project.controller.Api.FournisseurApi;
import com.licence.project.dto.FournisseurDto;
import com.licence.project.dto.FournisseurRapportDto;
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
    public FournisseurDto findByEmailFournisseur(String email) {
        return fournisseurService.findByEmail(email);
    }

    @Override
    public FournisseurDto findByNomFournisseur(String nom) {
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
    public void deleteFournisseur(Long id) {
        fournisseurService.delete(id);
    }

    @Override
    public FournisseurDto obtenirIdFournisseur(Long id) {
        return fournisseurService.obtenirId(id);
    }

    @Override
    public List<FournisseurDto> findAllByCriteria(FournisseurCriteria fournisseurCriteria) {
        return fournisseurService.findByCriteria(fournisseurCriteria);
    }

    @Override
    public List<FournisseurRapportDto> genererRapports(String nom) {
        return fournisseurService.genererRapports(nom);
    }
}

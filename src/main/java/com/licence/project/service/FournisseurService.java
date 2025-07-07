package com.licence.project.service;

import com.licence.project.Criteria.FournisseurCriteria;
import com.licence.project.dto.FournisseurDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface FournisseurService {

    List<FournisseurDto> fournisseurList();
    FournisseurDto findByEmail(String email);
    FournisseurDto findByNom(String nom);
    String creerFournisseur(FournisseurDto fournisseurDto);
    String updateFournisseur(FournisseurDto fournisseurDto);
    void delete(Long  id);
    FournisseurDto obtenirId(Long id);
    List<FournisseurDto> findByCriteria(FournisseurCriteria criteria);
}

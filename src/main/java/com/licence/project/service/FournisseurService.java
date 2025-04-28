package com.licence.project.service;

import com.licence.project.dto.FournisseurDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface FournisseurService {

    List<FournisseurDto> fournisseurList();
    FournisseurDto findByEmail(String email);
    FournisseurDto findByNom(String nom);
    String creerFournisseur(FournisseurDto fournisseurDto);
    String updateFournisseur(FournisseurDto fournisseurDto);
    void delete(Long  id);
    FournisseurDto obtenirId(Long id);
}

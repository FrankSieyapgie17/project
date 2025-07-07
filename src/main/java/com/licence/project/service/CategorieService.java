package com.licence.project.service;

import com.licence.project.dto.CategorieDto;

import java.util.List;

public interface CategorieService {
    List<CategorieDto> findAll();
    CategorieDto create(CategorieDto categorieDto);
    String updateCategorie(CategorieDto categorieDto);
    List<CategorieDto> obtenirParNom(String nom);
    CategorieDto obtenirById(Long id);
    void deleteCategorie(Long id);
    List<CategorieDto> findByAgent(String agent);

}

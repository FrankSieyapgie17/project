package com.licence.project.controller;

import com.licence.project.controller.Api.CategorieApi;
import com.licence.project.dto.CategorieDto;
import com.licence.project.service.CategorieService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RequiredArgsConstructor
@RestController
public class CategorieController implements CategorieApi {

    private final CategorieService categorieService;

    @Override
    public List<CategorieDto> findAllCategorie() {
        return categorieService.findAll();
    }

    @Override
    public CategorieDto createCategorie(CategorieDto categorieDto)  {
        return categorieService.create(categorieDto);
    }

    @Override
    public String updateCategorie(CategorieDto categorieDto) {
        return this.categorieService.updateCategorie(categorieDto);
    }

    @Override
    public List<CategorieDto> findByNomClientCategorie(String nom) {
        return categorieService.obtenirParNom(nom);
    }

    @Override
    public CategorieDto findByIdCategorie(Long id)  {
        return categorieService.obtenirById(id);
    }

    @Override
    public void deleteCategorie(Long id) {
        categorieService.deleteCategorie(id);
    }

    @Override
    public List<CategorieDto> findByAgent(String agent) {
        return categorieService.findByAgent(agent);
    }
}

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
    public List<CategorieDto> findAll() {
        return categorieService.findAll();
    }

    @Override
    public CategorieDto create(CategorieDto categorieDto)  {
        return categorieService.create(categorieDto);
    }

    @Override
    public String updateCategorie(CategorieDto categorieDto) {
        return this.categorieService.updateCategorie(categorieDto);
    }

    @Override
    public CategorieDto findByNom(String nom) {
        return categorieService.obtenirParNom(nom);
    }

    @Override
    public CategorieDto findById(Long id)  {
        return categorieService.obtenirById(id);
    }

    @Override
    public void delete(Long id) {
        categorieService.deleteCategorie(id);
    }
}

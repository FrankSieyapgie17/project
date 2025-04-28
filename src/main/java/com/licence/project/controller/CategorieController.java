package com.licence.project.controller;

import com.licence.project.controller.Api.CategorieApi;
import com.licence.project.dto.CategorieDto;
import com.licence.project.models.Categorie;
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
        return this.categorieService.findAll();
    }

    @Override
    public CategorieDto create(CategorieDto categorieDto)  {
        return this.categorieService.create(categorieDto);
    }

    @Override
    public String updateCategorie(CategorieDto categorieDto) {
        return this.categorieService.updateCategorie(categorieDto);
    }

    @Override
    public CategorieDto findByNom(String nom) {
        return this.findByNom(nom);
    }

    @Override
    public CategorieDto findById(Long id)  {
        return this.categorieService.obtenirById(id);
    }

    @Override
    public void delete(Long id) {
        this.categorieService.deleteCategorie(id);
    }
}

package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.dto.CategorieDto;
import com.licence.project.dto.RolesDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.UtilisateurRoleDto;
import com.licence.project.mapper.CategorieMapper;
import com.licence.project.models.Categorie;
import com.licence.project.repository.CategorieRepository;
import com.licence.project.service.CategorieService;
import com.licence.project.validator.CategorieValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;


@Slf4j
@RequiredArgsConstructor
@Service
public class CategorieServiceImpl implements CategorieService {


    private final CategorieMapper categorieMapper;
    private final CategorieRepository categorieRepository;
    @Override
    public List<CategorieDto> findAll() {
        return this.categorieRepository.findAll().stream()
                .map(categorieMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CategorieDto create(CategorieDto categorieDto) {
        List<String> errors = CategorieValidator.validation(categorieDto);
        if(!errors.isEmpty()){
            log.error("Invalid Categorie {}", categorieDto);
            throw new InvalidEntity("Cette catégorie est invalide", ErrorCodes.INVALID_CATEGORIE,errors);
        }
        return this.categorieMapper.toDto(this.categorieRepository.save(this.categorieMapper.toEntity(categorieDto)));
    }
    @Override
    public String updateCategorie(CategorieDto categorieDto) {
        if (categorieDto.getId() != null) {
            categorieMapper.toDto(this.categorieRepository.save(this.categorieMapper.toEntity(categorieDto)));
        }
        return "Mise à jour effectuée avec succès";
    }

    @Override
    public CategorieDto obtenirParNom(String nom) {
        if(!StringUtils.hasLength(nom)){
            log.error("Cette categorie est introuvable");
        }
        Optional<Categorie> cate = this.categorieRepository.findByNomCat(nom);
        CategorieDto cateDto = this.categorieMapper.toDto(cate.get());
        return Optional.of(cateDto).orElseThrow(()-> new EntityNotFoundException("La catégorie dont le nom est " + nom + "est introuvable",ErrorCodes.CATEGORIE_NOT_FOUND));
    }

    @Override
    public CategorieDto obtenirById(Long id) {
        if(id == null){
            log.error("La categorie  est introuvable dont l'ID est "+ id + " est introuvable");
            return null;
        }

        Categorie cat = this.categorieRepository.findById(id).orElseThrow(()->
                new EntityNotFoundException("La categorie  est introuvable dont l'ID est " + id +" est introuvable",
                        ErrorCodes.CATEGORIE_NOT_FOUND));
        return this.categorieMapper.toDto(cat);
    }

    @Override
    public void deleteCategorie(Long id) {

        if(id == null){
            log.error("id not found");
        } else {
            this.categorieRepository.deleteById(id);
        }

    }

}

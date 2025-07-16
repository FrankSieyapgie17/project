package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.Utils.ServiceUtils;
import com.licence.project.dto.CategorieDto;
import com.licence.project.mapper.CategorieMapper;
import com.licence.project.models.Log;
import com.licence.project.repository.CategorieRepository;
import com.licence.project.repository.LogRepository;
import com.licence.project.service.CategorieService;
import com.licence.project.service.LogService;
import com.licence.project.service.UtilisateurService;
import com.licence.project.validator.CategorieValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@Service
public class CategorieServiceImpl implements CategorieService {
    private final ServiceUtils serviceUtils;
    private final CategorieMapper categorieMapper;
    private final CategorieRepository categorieRepository;
    private final LogService logService;
    private final UtilisateurService utilisateurService;
    private final LogRepository logRepository;

    @Override
    public List<CategorieDto> findAll() {
        return categorieRepository.findAll().stream()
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
        categorieDto.setAgent(serviceUtils.currentUser().getNom());
        Log loggeur = logService.logAction("Enregistrement d'une catégorie", "Creation", "Table Categorie", utilisateurService.getCurrentUser());
        logRepository.save(loggeur);
        return categorieMapper.toDto(categorieRepository.save(categorieMapper.toEntity(categorieDto)));
    }
    @Override
    public String updateCategorie(CategorieDto categorieDto) {
        if (categorieDto.getId() != null) {
            categorieMapper.toDto(categorieRepository.save(categorieMapper.toEntity(categorieDto)));
            Log loggeur = logService.logAction("Mise à jour d'une catégorie", "UPDATE", "Table Categorie", utilisateurService.getCurrentUser());
            logRepository.save(loggeur);
        }
        return "Mise à jour effectuée avec succès";
    }

    @Override
    public List<CategorieDto> obtenirParNom(String nom) {
        if(!StringUtils.hasLength(nom)){
            log.error("Cette categorie est introuvable");
        }
        return categorieMapper.toDto(categorieRepository.findByNomCat(nom));
    }

    @Override
    public CategorieDto obtenirById(Long id) {
        if(id == null){
            throw new InvalidOperationException
                    ("La categorie  est introuvable dont l'ID est "+ id + " est introuvable", ErrorCodes.CATEGORIE_NOT_FOUND);
        }
        return categorieRepository.findById(id).
                map(categorieMapper::toDto).orElseThrow(()->
                        new EntityNotFoundException("La categorie dont l'ID est " + id +" est introuvable",
                ErrorCodes.CATEGORIE_NOT_FOUND));
    }

    @Override
    public void deleteCategorie(Long id) {

        if(id == null){
            log.error("id not found");
        } else {
            categorieRepository.deleteById(id);
        }
    }

    @Override
    public List<CategorieDto> findByAgent(String agent) {
        if(!StringUtils.hasLength(agent)){
            log.error("Aucune Categorie n'a été enresgistrée par par " + agent, ErrorCodes.CATEGORIE_NOT_FOUND);
        }
        return categorieMapper.toDto(categorieRepository.findByAgent(agent));
    }
}

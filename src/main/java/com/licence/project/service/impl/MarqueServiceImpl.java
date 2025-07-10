package com.licence.project.service.impl;

import com.licence.project.Criteria.MarqueCriteria;
import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.Utils.MethodeUtils;
import com.licence.project.dto.MarqueDto;
import com.licence.project.mapper.MarqueMapper;
import com.licence.project.models.Log;
import com.licence.project.models.Marque;
import com.licence.project.repository.LogRepository;
import com.licence.project.repository.MarqueRepository;
import com.licence.project.service.LogService;
import com.licence.project.service.MarqueService;
import com.licence.project.service.UtilisateurService;
import com.licence.project.specification.FournisseurSpecification;
import com.licence.project.specification.MarqueSpecification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class MarqueServiceImpl implements MarqueService {
    private final MarqueRepository marqueRepository;
    private final MarqueMapper marqueMapper;
    private final UtilisateurService utilisateurService;
    private final LogService logService;
    private final LogRepository logRepository;

    @Override
    public MarqueDto findByNom(String nom) {
        if(!StringUtils.hasLength(nom)){
            log.error("Marque sans nom introuvable dans le systeme");
            throw new EntityNotFoundException("", ErrorCodes.MARQUE_NOT_FOUND);
        }
        return marqueRepository.findByNomMarque(nom).map(marqueMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("Aucune marque avec ce nom n'existe dans notre système", ErrorCodes.MARQUE_NOT_FOUND));
    }

    @Override
    public MarqueDto findById(Long id) {
        if(id == null){
            throw new InvalidOperationException("la marque avec l'ID" + id + "n'existe pas notre système");
        }
        return marqueRepository.findById(id).map(marqueMapper::toDto)
                .orElseThrow(()->  new EntityNotFoundException("La marque dont l'ID est " + id +" est introuvable",
                        ErrorCodes.MARQUE_NOT_FOUND));
    }

    @Override
    public List<MarqueDto> findAll() {
        return marqueRepository.findAll()
                .stream().map(marqueMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public String delete(Long id) {
        if(id == null) {
            log.error("id not found");
            throw new EntityNotFoundException("id not found", ErrorCodes.MARQUE_NOT_FOUND);
        }
        marqueRepository.deleteById(id);
        Log loggeur = logService.logAction("Suppression de marque", "Suppression", "Table Marque", utilisateurService.getCurrentUser());
        logRepository.save(loggeur);
        return "Marque supprimée avec sucès";
    }

    @Override
    public String update(MarqueDto marqueDto) {
        if(marqueDto.getId() != null) {
            marqueMapper.toDto(marqueRepository.save(marqueMapper.toEntity(marqueDto)));
        }
        Log loggeur = logService.logAction("Modification de la larque", "Modification", "Table Marque", utilisateurService.getCurrentUser());
        logRepository.save(loggeur);
        return "Marque mis à jour avec  succes";
    }

    @Override
    public String add(MarqueDto marqueDto) {
        List<String> errors = new ArrayList<>();
        if(!errors.isEmpty()){
            log.error("Invalid Marque {}", marqueDto);
            throw new InvalidEntity("Cette marque est invalide", ErrorCodes.INVALID_MARQUE,errors);
        }
        Marque marque = new Marque();
        marque.setNomMarque(marqueDto.getNomMarque());
        marque.setActif(marqueDto.isActif());
        marqueMapper.toDto(marqueRepository.save(marque));

        Log loggeur = logService.logAction("Création d'une nouvelle marque", "Création", "Table Marque", utilisateurService.getCurrentUser());
        logRepository.save(loggeur);
        return "Marque crée avec succes";
    }

    @Override
    public List<MarqueDto> findByCriteria(MarqueCriteria criteria) {
        Pageable p = MethodeUtils.findAllByCriteria(criteria.getClassement(), criteria.getTypeClassement(), criteria.getLimite(), criteria);
        return marqueMapper.toDto(
                marqueRepository.findAll(MarqueSpecification.getSpecification(criteria), p).getContent());
    }
}

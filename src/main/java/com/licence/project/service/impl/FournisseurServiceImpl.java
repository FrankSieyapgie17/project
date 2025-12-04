package com.licence.project.service.impl;

import com.licence.project.Criteria.FournisseurCriteria;
import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Utils.MethodeUtils;
import com.licence.project.Utils.ServiceUtils;
import com.licence.project.dto.FournisseurDto;
import com.licence.project.dto.FournisseurRapportDto;
import com.licence.project.dto.ProduitRecuDto;
import com.licence.project.mapper.FournisseurMapper;
import com.licence.project.mapper.ProduitsMapper;
import com.licence.project.mapper.UtilisateurMapper;
import com.licence.project.models.*;
import com.licence.project.repository.*;
import com.licence.project.service.FournisseurService;
import com.licence.project.service.LogService;
import com.licence.project.specification.FournisseurSpecification;
import com.licence.project.validator.FournisseurValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class FournisseurServiceImpl implements FournisseurService {

    private final FournisseurRepository fournisseurRepository;
    private final FournisseurMapper fournisseurMapper;
    private final ReceptionRepository receptionRepository;
    private final ProduitsRecuRepository produitsRecuRepository;
    private final ServiceUtils serviceUtils;
    private final UtilisateurMapper utilisateurMapper;
    private final LogService logService;
    private final ProduitsRepository produitsRepository;
    private final ProduitsMapper produitsMapper;
    private final LogRepository logRepository;

    @Override
    public List<FournisseurDto> fournisseurList() {
        return fournisseurRepository.findAll()
                .stream().map(fournisseurMapper::toDto)
                .collect(Collectors.toList());
    }



    @Override
    public FournisseurDto findByEmail(String email) {
        if(!StringUtils.hasLength(email)){
            log.error("Email introuvble");
            throw new EntityNotFoundException("Aucun fournisseur avec cet email n'existe dans notre système"
                    , ErrorCodes.FOURNISSEUR_NOT_FOUND);
        }

        return fournisseurRepository.findFournisseurByEmail(email).map(fournisseurMapper::toDto)
                .orElseThrow(()-> new EntityNotFoundException("le fournisseur dont l'email est  " + email +
                        " est introuvable", ErrorCodes.FOURNISSEUR_NOT_FOUND));
    }

    @Override
    public FournisseurDto findByNom(String nom) {
        if(!StringUtils.hasLength(nom)){
            log.error("Fournisseur introuvble");
            return null;
        }
        return fournisseurRepository.findFournisseurByNomFour(nom).map(fournisseurMapper::toDto).orElseThrow(()->
                new EntityNotFoundException("le client dont le nom est " + nom + " est introuvable"
                        , ErrorCodes.FOURNISSEUR_NOT_FOUND));
    }

    @Override
    public String creerFournisseur(FournisseurDto fournisseurDto) {
        List<String> errors = FournisseurValidator.validation(fournisseurDto);
        if(!errors.isEmpty()){
            log.error("Invalid fournisseur {}", fournisseurDto);
            throw new InvalidEntity("Les informations de ce fournisseur ne sont pas valides",
                    ErrorCodes.INVALID_FOURNISSEUR, errors);
        }

        Fournisseur fournis = new Fournisseur();
        fournis.setEmail(fournisseurDto.getEmail());
        fournis.setAdresse(fournisseurDto.getAdresse());
        fournis.setActif(fournisseurDto.isActif());
        fournis.setContact(fournisseurDto.getContact());
        fournis.setMontant(fournisseurDto.getMontant());
        fournis.setPrenom(fournisseurDto.getPrenom());
        fournis.setNumTel(fournisseurDto.getNumTel());
        fournis.setVille(fournisseurDto.getVille());
        fournis.setNomFour(fournisseurDto.getNomFour());
        fournis.setDateCreation(fournisseurDto.getDateCreation());
        fournis.setDateDerniereMod(fournisseurDto.getDateDerniereMod());

        fournisseurMapper.toDto(fournisseurRepository.save(fournis));
        Log loggeur = logService.logAction("la création d'un compte fournisseur","Creation d'un compte fournisseur","Table Fournisseur", utilisateurMapper.toDto(serviceUtils.currentUser()));
        logRepository.save(loggeur);
        return "Fournisseur créé avec succès";
    }

    @Override
    public String updateFournisseur( FournisseurDto fournisseurDto) {
        if(fournisseurDto.getId()!=null){
            fournisseurMapper.toDto(fournisseurRepository.save(fournisseurMapper.toEntity(fournisseurDto)));
        }
        Log loggeur = logService.logAction("Mise à jour d'un compte fournisseur","Creation d'un compte fournisseur",
                "Table Fournisseur", utilisateurMapper.toDto(serviceUtils.currentUser()));
        logRepository.save(loggeur);
        return "mise à jour effectuée";
    }

    @Override
    public void delete(Long id) {
        if(id == null){
            log.error("l'Id " + id + "est introuvable");
            return;
        }
        Log loggeur = logService.logAction("Suppression d'un compte fournisseur","Suppression",
                "Table Fournisseur", utilisateurMapper.toDto(serviceUtils.currentUser()));
        logRepository.save(loggeur);
        fournisseurRepository.deleteById(id);
    }

    @Override
    public FournisseurDto obtenirId(Long id) {
        if(id == null){
            log.error("Fournisseur Introuvable");
            return null;
        }
        Optional<Fournisseur> optional = fournisseurRepository.findById(id);
        FournisseurDto clientDto = fournisseurMapper.toDto(optional.get());
        return Optional.of(clientDto).orElseThrow(()->
                new EntityNotFoundException("Le fournisseur dont l'id est " + id + "est introuvable dans la base de données",ErrorCodes.FOURNISSEUR_NOT_FOUND));
    }

    @Override
    public List<FournisseurDto> findByCriteria(FournisseurCriteria criteria) {
        Pageable p = MethodeUtils.findAllByCriteria(criteria.getClassement(), criteria.getTypeClassement(), criteria.getLimite(), criteria);
        return fournisseurMapper.toDto(
                fournisseurRepository.findAll(FournisseurSpecification.getSpecification(criteria), p).getContent());
    }

    @Override
    public List<FournisseurRapportDto> genererRapports(String nom) {
        return fournisseurRepository.findAll().stream()
                .filter(f -> nom == null || f.getNomFour().toLowerCase().contains(nom.toLowerCase()))
                .map(fournisseur -> {
                    List<Reception> receptions = receptionRepository.findReceptionsByFournisseurId(fournisseur.getId());

                    List<ProduitRecuDto> produitsRecus = new ArrayList<>();
                    int totalQuantite = 0;
                    LocalDateTime derniereReception = null;

                    for (Reception reception : receptions) {
                        List<ProduitsRecu> produits = produitsRecuRepository.findByReceptionId(reception.getId());

                        for (ProduitsRecu produitRecu : produits) {
                           Produits produitOpt = produitsRepository.findById(produitRecu.getProduits().getId()).orElseThrow(()-> new EntityNotFoundException("produits introuvables", ErrorCodes.PRODUCT_NOT_FOUND));


                            produitsRecus.add(
                                    ProduitRecuDto.builder()
                                            .produits(produitsMapper.toDto(produitOpt))
                                            .quantite(produitRecu.getQuantite())
                                            .dateRecep(produitRecu.getDateRecep())
                                            .build()
                            );
                            totalQuantite += produitRecu.getQuantite();

                            if (derniereReception == null || produitRecu.getDateRecep().isAfter(derniereReception)) {
                                derniereReception = produitRecu.getDateRecep();
                            }
                        }
                    }

                    return FournisseurRapportDto.builder()
                            .nom(fournisseur.getNomFour() + " " + fournisseur.getPrenom())
                            .email(fournisseur.getEmail())
                            .ville(fournisseur.getVille())
                            .totalProduitsRecus(totalQuantite)
                            .derniereReception(derniereReception)
                            .produitsRecus(produitsRecus)
                            .build();
                }).collect(Collectors.toList());
    }

}

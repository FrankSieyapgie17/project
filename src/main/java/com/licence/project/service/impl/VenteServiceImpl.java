package com.licence.project.service.impl;


import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.StockageDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.mapper.ProduitsMapper;
import com.licence.project.mapper.VenteMapper;
import com.licence.project.models.*;
import com.licence.project.repository.ProduitsRepository;
import com.licence.project.repository.VenteRepository;
import com.licence.project.service.StockageService;
import com.licence.project.service.VenteService;
import com.licence.project.validator.VenteValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Slf4j
@Service
@RequiredArgsConstructor
public class VenteServiceImpl implements VenteService {

    private final VenteRepository venteRepository;
    private final VenteMapper venteMapper;
    private final VenteValidator venteValidator;
    private final ProduitsRepository produitsRepository;
    private final ProduitsMapper produitsMapper;
    private final StockageService stockageService;

    @Override
    public List<VenteDto> venteList() {
        return venteRepository.findAll()
                .stream().map(venteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public VenteDto findByDate(LocalDateTime date) {
        if(date == null){
            log.error("Vente(s) introuvable(s)");
            return null;
        }

        Optional<Vente> opVente = venteRepository.findByDateVente(date);
        VenteDto opVenteDto = venteMapper.toDto(opVente.get());
        return Optional.of(opVenteDto).orElseThrow(()->
                new EntityNotFoundException("Aucune vente correspondant à ce statut n'existe", ErrorCodes.VENTE_NOT_FOUND)) ;
    }

    @Override
    public VenteDto findByStatut(StatutVente statutVente) {
        if(statutVente == null){
            log.error("Vente(s) introuvable(s)");
            return null;
        }

        Optional<Vente> opVente = venteRepository.findByStatut(statutVente);
        VenteDto opVenteDto = venteMapper.toDto(opVente.get());
        return Optional.of(opVenteDto).orElseThrow(()->
                new EntityNotFoundException("Aucune vente correspondant à ce statut n'existe", ErrorCodes.VENTE_NOT_FOUND)) ;
    }

    @Override
    public String creerVente(VenteDto venteDto) {
        List<String> errorsVente = venteValidator.validation(venteDto);
        if(!errorsVente.isEmpty()){
            log.error("Cette vente n'est oas valide");
            throw new InvalidEntity("Cette vente n'est paas valide", ErrorCodes.INVALID_VENTE, errorsVente);
        }

        List<String> errorsProduct = new ArrayList<>();
        Optional<Produits> produits = produitsRepository.findById(venteDto.getProduitsDto().getId());
        if(produits.isEmpty()){
            errorsProduct.add("Aucun produit avece l'identifiant " + venteDto.getProduitsDto().getId() + " n'a été trouvé dans notre système");

        }
        if(!errorsProduct.isEmpty()){
            log.error("Un ou plusieurs produit (s) n'ont pas été trouvés dans notre base de données {}", errorsProduct);
            throw new InvalidEntity("Produit (s) introuvable (s)", ErrorCodes.PRODUCT_NOT_FOUND, errorsProduct);
        }

       venteMapper.toDto(venteRepository.save(venteMapper.toEntity(venteDto)));
        updateStockage(venteMapper.toEntity(venteDto));
        return "vente effectué avec succès";
    }


    @Override
    public String updateVente(VenteDto venteDto) {
        if(venteDto.getId() != null){
            venteMapper.toDto(venteRepository.save(venteMapper.toEntity(venteDto)));
        }
        return "vente mis à jour avec succès";
    }

    @Override
    public void delete(Long id) {
        if(id == null){
            log.error("Vente introuvable");
            return ;
        }
        venteRepository.deleteById(id);
    }

    @Override
    public VenteDto obtenirId(Long id) {
        if(id == null){
            log.error("Vente introvable");
            return null;
        }
        Optional<Vente> obVente = venteRepository.findById(id);

        VenteDto dtoVente = venteMapper.toDto(obVente.get());

        return Optional.of(dtoVente).orElseThrow(()->
                new EntityNotFoundException("La vente dont l'ID est" + id + "est introuvable",
                        ErrorCodes.VENTE_NOT_FOUND));

    }

    @Override
    public void venteProduit(Long id, int quantite) {
        Optional<Produits> opProd = produitsRepository.findById(id);
        ProduitsDto opProdDto = produitsMapper.toDto(opProd.get());

        Optional.of(opProdDto).orElseThrow(()-> new EntityNotFoundException(""));

        if(opProdDto.getQuantite() < quantite){
            log.error("La quantité de produits en stock est insuffisante");
            throw new RuntimeException("Vous n'avez pas assez de produits pour effectuer ce vente. il vous reste "+ opProdDto.getQuantite() + " en stock");
        }

         opProdDto.setQuantite(opProdDto.getQuantite() - quantite);
        produitsMapper.toDto(produitsRepository.save(produitsMapper.toEntity(opProdDto)));

    }

    public void updateStockage (Vente vend) {
                    StockageDto stockageDto = StockageDto.builder()
                            .produitsDto(produitsMapper.toDto(vend.getProduits()))
                            .quantite(vend.getQuantite())
                            .sourceStock(SourceStock.Vente)
                            .typeStock(TypeStock.SORTIE)
                            .lastStockageDate(vend.getDateVente())
                            .build();

                    stockageService.removStock(stockageDto);
                }
    }


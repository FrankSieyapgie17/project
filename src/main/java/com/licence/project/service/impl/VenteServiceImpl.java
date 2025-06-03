package com.licence.project.service.impl;


import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.dto.*;
import com.licence.project.mapper.ClientMapper;
import com.licence.project.mapper.LigneVenteMapper;
import com.licence.project.mapper.ProduitsMapper;
import com.licence.project.mapper.VenteMapper;
import com.licence.project.models.*;
import com.licence.project.repository.ClientRepository;
import com.licence.project.repository.LigneVenteRepository;
import com.licence.project.repository.ProduitsRepository;
import com.licence.project.repository.VenteRepository;
import com.licence.project.service.StockageService;
import com.licence.project.service.VenteService;
import com.licence.project.validator.ProduitsValidator;
import com.licence.project.validator.VenteValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Slf4j
@RequiredArgsConstructor
public class VenteServiceImpl implements VenteService {

    private final VenteRepository venteRepository;
    private final VenteMapper venteMapper;
    private final VenteValidator venteValidator;
    private final ProduitsRepository produitsRepository;
    private final ProduitsMapper produitsMapper;
    private StockageService stockageService;
    private final LigneVenteMapper ligneVenteMapper;
    private final LigneVenteRepository ligneVenteRepository;
    private final ClientRepository clientRepository;
    private ClientMapper clientMapper;

    @Override
    public List<VenteDto> venteList() {
        return venteRepository.findAll()
                .stream().map(venteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public VenteDto findByDate(LocalDateTime date) {
        if (date == null) {
            log.error("Vente(s) introuvable(s)");
            return null;
        }

        Optional<Vente> opVente = venteRepository.findByDateVente(date);
        VenteDto opVenteDto = venteMapper.toDto(opVente.get());
        return Optional.of(opVenteDto).orElseThrow(() ->
                new EntityNotFoundException("Aucune vente correspondant à ce statut n'existe", ErrorCodes.VENTE_NOT_FOUND));
    }

    @Override
    public VenteDto findByStatut(StatutVente statutVente) {
        if (statutVente == null) {
            log.error("Vente(s) introuvable(s)");
            return null;
        }

        Optional<Vente> opVente = venteRepository.findByStatut(statutVente);
        VenteDto opVenteDto = venteMapper.toDto(opVente.get());
        return Optional.of(opVenteDto).orElseThrow(() ->
                new EntityNotFoundException("Aucune vente correspondant à ce statut n'existe", ErrorCodes.VENTE_NOT_FOUND));
    }

    @Override
    public String creerVente(VenteDto venteDto, UtilisateurDto utilisateurDto) {
        List<String> errorsVente = venteValidator.validation(venteDto);
        if (!errorsVente.isEmpty()) {
            log.error("Cette vente n'est pas valide");
            throw new InvalidEntity("Cette vente n'est pas valide", ErrorCodes.INVALID_VENTE, errorsVente);
        }
        if (venteDto != null && venteDto.isProduitVendu()) { // il s'agira d'une modif si c'est le cas
            log.error("Vous ne pouvez pas modifier une vente lorsqu'elle est déjà effectuée");
            throw new InvalidOperationException("Impossible de modifier une vente lorsq'elle est déjà effectuée ", ErrorCodes.VENTE_NON_MODIFIABLE);

        }

        List<String> prodErors = new ArrayList<>();

        venteDto.getLigneVenteDtos().forEach(ligneVenteDto -> {
            Optional<Produits> prod = produitsRepository.findById(ligneVenteDto.getProduitsDto().getId());

            if (prod.isEmpty()) {
                log.error("Aucun article trouvé dans la BD avec cet ID" + ligneVenteDto.getProduitsDto().getId());
            }

            if (!prodErors.isEmpty()) {
                log.error("Ce Produit n'est pas valide {}", prodErors);
                throw new InvalidEntity("Ce produit n'est pas valide", ErrorCodes.INVALID_VENTE, prodErors);
            }
        });
        Vente saved = venteRepository.save(venteMapper.toEntity(venteDto));
        venteDto.getLigneVenteDtos().forEach(ligneVenteDto -> {
                    LigneVente ligneVente = ligneVenteMapper.toEntity(ligneVenteDto);
                    ligneVente.setVente(saved);
                    ligneVenteRepository.save(ligneVente);
                }
        );
        venteMapper.toDto(saved);
        venteDto.setStatut(StatutVente.VENDU);
        updateStockage(venteDto.getId());
        return "vente effectué avec succès";
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            log.error("Vente introuvable");
            return;
        }
        venteRepository.deleteById(id);
    }

    @Override
    public VenteDto updateStatusVente(Long idVente, StatutVente statutVente) {
        checkIdVente(idVente);
        if(!StringUtils.hasLength(String.valueOf(statutVente))){
            log.error("Le status de la vente est null");
            throw  new InvalidOperationException("Impossible de modifier le status d'une vente dont l'ID est null ", ErrorCodes.VENTE_NON_MODIFIABLE);
        }

        VenteDto ventedto = obtenirId(idVente);
        if(ventedto.isProduitVendu()){
            log.error("Vous ne pouvez pas modifier une vente lorsq'elle est déjà soumise");
            throw  new InvalidOperationException("Impossible de modifier une vente lorsq'elle est déjà soumise ", ErrorCodes.VENTE_NON_MODIFIABLE);
        }
        VenteDto dto = checkStatusVente(idVente);
        ventedto.setStatut(statutVente);
        return venteMapper.toDto(venteRepository.save(venteMapper.toEntity(ventedto)));
    }


    @Override
    public VenteDto updateQteVente(Long idVente, Long idLigVente, Integer quantite) {
        checkIdVente(idVente);
        checkLigneVente(idLigVente);

        if(quantite == null) {
            log.error("La quantité est null");
            throw new InvalidOperationException("Impossible de modifier une vente avec une quantite nulle ", ErrorCodes.VENTE_NON_MODIFIABLE);
        }

        VenteDto ventedto = obtenirId(idVente);
        if(ventedto.isProduitVendu()){
            log.error("Vous ne pouvez pas modifier une ligne de vente lorsq'elle est déjà soumise");
            throw  new InvalidOperationException("Impossible de modifier une vente lorsq'elle est déjà soumise ", ErrorCodes.VENTE_NON_MODIFIABLE);
        }
            VenteDto dto = checkStatusVente(idVente);
        Optional<LigneVente> ligneVenteOpt = ligneVenteRepository.findById(idLigVente);
        if(ligneVenteOpt.isEmpty()) {
            throw new EntityNotFoundException("Aucune ligne de vente n'a été trouvée avec l'ID " + idLigVente, ErrorCodes.LIGNE_DE_VENTE_NOT_FOUND);
        }
        LigneVente ligVente = ligneVenteOpt.get();
        ligVente.setQuantite(quantite);
        ligneVenteRepository.save(ligVente);
        return ventedto;
    }


    @Override
    public VenteDto modifierClient(Long idVente, Long idClient) {
        checkIdVente(idVente);
        checkIdClient(idClient);
        VenteDto venteDto = obtenirId(idVente);

        if(venteDto.isProduitVendu()){
            log.error("Vous ne pouvez pas modifier une vente lorsq'elle est déjà effectuée");
            throw new InvalidOperationException("Impossible de modifier une vente lorsq'elle est déjà soumise ", ErrorCodes.VENTE_NON_MODIFIABLE);
        }
            VenteDto opVente = checkStatusVente(idVente);
        Optional<Client> opClient = clientRepository.findById(idClient);
        if(opClient.isEmpty()){
            log.error("Nous ne trouvons aucun client avec cette id : {} ", idClient);
            throw new EntityNotFoundException("Aucun client avec l'id " + idClient + " n'est trouvé dans notre système", ErrorCodes.CLIENT_NOT_FOUND);
        }
        ClientDto dto = clientMapper.toDto(opClient.get());
        venteDto.setClientDto(dto);

        return venteMapper.toDto(venteRepository.save(venteMapper.toEntity(venteDto)));
    }

    @Override
    public VenteDto modifierProduit(Long idVente, Long idLigVente, Long idProd) {
        checkIdVente(idVente);
        checkLigneVente(idLigVente);
        checkIdProduit(idProd);
        VenteDto venteDto = checkStatusVente(idVente);

        Optional<LigneVente> opLigVente = ligneVenteRepository.findById(idLigVente);
        if(opLigVente.isEmpty()) {
            throw new InvalidOperationException("Aucune ligne de vente n'a été trouvé l'ID " +idLigVente , ErrorCodes.VENTE_NON_MODIFIABLE);
        }
        Optional<Produits> opProd = produitsRepository.findById(idProd);
        if(opProd.isEmpty()){
            log.error("Aucun produit n'a été trouvé avec cet ID");
            throw new EntityNotFoundException("Aucun produit avec l'id " + idProd + " n'est trouvé dans notre système", ErrorCodes.PRODUCT_NOT_FOUND);
        }

        List<String> errors = ProduitsValidator.validation(produitsMapper.toDto(opProd.get()));
        if (!errors.isEmpty()){
            throw new InvalidEntity("Le produit est invalide", ErrorCodes.INVALID_PRODUCT, errors);
        }

        LigneVenteDto lineVenteSaved = ligneVenteMapper.toDto(opLigVente.get());
        lineVenteSaved.setProduitsDto(produitsMapper.toDto(opProd.get()));
        ligneVenteRepository.save(ligneVenteMapper.toEntity(lineVenteSaved));
        return venteDto;
    }

    @Override
    public VenteDto deleteProduit(Long idVente, Long idLigVente) {
        checkIdVente(idVente);
        checkLigneVente(idLigVente);
        VenteDto venteDto = checkStatusVente(idVente);

        Optional<LigneVente> ligVente = ligneVenteRepository.findById(idLigVente);
        if(ligVente.isEmpty()) {
            throw new InvalidOperationException("Aucune ligne de vente n'a été trouvé l'ID " +idLigVente , ErrorCodes.VENTE_NON_MODIFIABLE);
        }
            ligneVenteRepository.deleteById(idLigVente);
        return venteDto;
    }

    @Override
    public List<LigneVenteDto> findAllLigneVenteByVente(Long idVente) {
        return ligneVenteRepository.findAllByVenteId(idVente)
                .stream().map(ligneVenteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public VenteDto obtenirId(Long id) {
        if (id == null) {
            log.error("Vente introvable");
            return null;
        }
        Optional<Vente> obVente = venteRepository.findById(id);

        VenteDto dtoVente = venteMapper.toDto(obVente.get());

        return Optional.of(dtoVente).orElseThrow(() ->
                new EntityNotFoundException("La vente dont l'ID est" + id + "est introuvable",
                        ErrorCodes.VENTE_NOT_FOUND));

    }

    @Override
    public void venteProduit(Long id, int quantite) {
        Optional<Produits> opProd = produitsRepository.findById(id);
        ProduitsDto opProdDto = produitsMapper.toDto(opProd.get());

        Optional.of(opProdDto).orElseThrow(() -> new EntityNotFoundException(""));

        if (opProdDto.getQuantite() < quantite) {
            log.error("La quantité de produits en stock est insuffisante");
            throw new RuntimeException("Vous n'avez pas assez de produits pour effectuer ce vente. il vous reste " + opProdDto.getQuantite() + " en stock");
        }

        opProdDto.setQuantite(opProdDto.getQuantite() - quantite);
        produitsMapper.toDto(produitsRepository.save(produitsMapper.toEntity(opProdDto)));

    }

    private void checkIdVente(Long idVente) {
        if (idVente == null) {
            log.error("L'ID de la vente est nulle");
            throw new InvalidOperationException("Impossible de modifier le status d'une vente dont l'ID est null " + idVente, ErrorCodes.VENTE_NON_MODIFIABLE);
        }
    }

    private void checkIdClient(Long idClient) {
        if (idClient == null) {
            log.error("L'ID du client est null");
            throw new InvalidOperationException("Impossible de modifier une vente dont l'ID dfe ce client est null ", ErrorCodes.VENTE_NON_MODIFIABLE);
        }
    }

    private void checkIdProduit(Long idProd) {
        if (idProd == null) {
            log.error("l'ID du produit est nulle");
            throw new InvalidOperationException("Impossible de modifier un produit dont l'ID est null ", ErrorCodes.VENTE_NON_MODIFIABLE);
        }
    }

    private  void checkLigneVente(Long idLigVente) {
        if(idLigVente == null) {
            log.error("L'ID de la ligne de vente est null");
            throw new InvalidOperationException("Impossible de modifier une vente avec une ligne de vente nulle ", ErrorCodes.VENTE_NON_MODIFIABLE);
        }

    }


    private VenteDto checkStatusVente(Long idVente) {
        VenteDto venDto = obtenirId(idVente);
        if (venDto.isProduitVendu()) {
            log.error("Vous ne pouvez pas modifier le statut d'une vente lorsq'elle est déjà effectuée");
            throw new InvalidOperationException("Impossible de modifier le statut d'une vente lorsq'elle est déjà livrée " + venDto.getClientDto().getId() + " n'est trouvé dans notre système", ErrorCodes.COMMANDE_NON_MODIFIABLE);
        }
        return venDto;
    }

    private void updateStockage(Long idVente) {
        List<LigneVente> ligneVentes = ligneVenteRepository.findAllById(Collections.singleton(idVente));
        ligneVentes.forEach(ligne -> {
            StockageDto stockageDto = StockageDto.builder()
                    .sourceStock(SourceStock.Vente)
                    .typeStock(TypeStock.SORTIE)
                    .quantite(ligne.getQuantite())
                    .lastStockageDate(ligne.getVente().getDateVente())
                    .build();

            stockageService.removStock(stockageDto);
        });
    }
}


package com.licence.project.service.impl;


import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.Utils.ServiceUtils;
import com.licence.project.dto.*;
import com.licence.project.mapper.*;
import com.licence.project.models.Client;
import com.licence.project.models.LigneVente;
import com.licence.project.models.Produits;
import com.licence.project.models.Vente;
import com.licence.project.models.enumeration.SourceStock;
import com.licence.project.models.enumeration.StatutVente;
import com.licence.project.models.enumeration.TypeStock;
import com.licence.project.repository.*;
import com.licence.project.service.LogService;
import com.licence.project.service.StockageService;
import com.licence.project.service.VenteService;
import com.licence.project.validator.ProduitsValidator;
import com.licence.project.validator.VenteValidator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class VenteServiceImpl implements VenteService {

    private final VenteRepository venteRepository;
    private final VenteMapper venteMapper;
    private final ProduitsRepository produitsRepository;
    private final ProduitsMapper produitsMapper;
    private final StockageService stockageService;
    private final LigneVenteMapper ligneVenteMapper;
    private final LigneVenteRepository ligneVenteRepository;
    private final StockageMapper stockageMapper;
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;
    private final UtilisateurMapper utilisateurMapper;
    private final LogService logService;
    private final ServiceUtils serviceUtils;
    private final StockageRepository stockageRepository;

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
        return venteRepository.findByDateVente(date).map(venteMapper::toDto)
                .orElseThrow(() ->
                new EntityNotFoundException("Aucune vente correspondant à ce statut n'existe", ErrorCodes.VENTE_NOT_FOUND));
    }

    @Override
    public List<VenteDto> findAllByStatut(StatutVente statutVente) {
        if (statutVente == null) {
            log.error("Statut de vente null");
            throw new InvalidOperationException("Le statut est requis", ErrorCodes.INVALID_VENTE);
        }

        List<Vente> ventes = venteRepository.findAllByStatut(statutVente);

        if (ventes.isEmpty()) {
            throw new EntityNotFoundException("Aucune vente avec le statut : " + statutVente, ErrorCodes.VENTE_NOT_FOUND);
        }

        return ventes.stream()
                .map(venteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public String creerVente(VenteDto venteDto) {
            List<String> errorsVente = VenteValidator.validation(venteDto);
            if (!errorsVente.isEmpty()) {
                log.error("Cette vente n'est pas valide");
                throw new InvalidEntity("Cette vente n'est pas valide", ErrorCodes.INVALID_VENTE, errorsVente);
            }
            if (venteDto != null && venteDto.isProduitVendu()) { // il s'agira d'une modif si c'est le cas
                log.error("Vous ne pouvez pas modifier une vente lorsqu'elle est déjà effectuée");
                throw new InvalidOperationException("Impossible de modifier une vente lorsq'elle est déjà effectuée ", ErrorCodes.VENTE_NON_MODIFIABLE);
            }

            Client client = clientRepository.findById(venteDto.getClientDto().getId()).orElseThrow(() -> new EntityNotFoundException("Le client avec l'id " + venteDto.getClientDto().getId() + "est introuvable dans notres système"));
            ClientDto clientDto = clientMapper.toDto(client);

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
            saved.setClient(client);

            venteDto.getLigneVenteDtos().forEach(ligneVenteDto -> {

                        LigneVente ligneVente = ligneVenteMapper.toEntity(ligneVenteDto);
                Produits produit = produitsRepository.findById(ligneVenteDto.getProduitsDto().getId())
                        .orElseThrow(() -> new EntityNotFoundException("Produit non trouvé"));

                        ligneVente.setVente(saved);
                        ligneVente.setProduits(produit);
                        ligneVente.setQuantite(ligneVenteDto.getQuantite());
                        ligneVente.setPrixUnitaire(ligneVenteDto.getPrixUnitaire());
                        ligneVente.setTotal(ligneVenteDto.getTotal());
                        ligneVenteRepository.save(ligneVente);

                int oldQuantity = produit.getQuantite();
                int quantiteDemandee = ligneVente.getQuantite();
                int quantitySaved = oldQuantity - quantiteDemandee;

                produit.setQuantite(quantitySaved);

                if (quantitySaved < produit.getQuantiteSeuil()) {
                    throw new InvalidOperationException(
                            "Sortie impossible : le stock tomberait sous le seuil critique",
                            ErrorCodes.STOCK_EN_DESSOUS_DU_SEUIL
                    );
                }

                StockageDto stockageDto = new  StockageDto();
                stockageDto.setProduitsDto(ligneVenteDto.getProduitsDto());
                stockageDto.setTypeStock(TypeStock.SORTIE);
                stockageDto.setSourceStock(SourceStock.Vente);
                stockageDto.setQuantite(quantitySaved);
                stockageDto.setLastStockageDate(ligneVente.getProduits().getDateDernierMod());
                stockageService.removStock(stockageDto);
                stockageRepository.save(stockageMapper.toEntity(stockageDto));
             });

            venteMapper.toDto(saved);
            venteDto.setStatut(StatutVente.VENDU);
            //logService.logAction("Ventes de produits","Vente","Table Vente", utilisateurMapper.toDto(serviceUtils.currentUser()));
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
    @Transactional
    public VenteDto updateQteVente(Long idVente, Long idLigVente, Integer nouvelleQuantite) {
        checkIdVente(idVente);
        checkLigneVente(idLigVente);

        if (nouvelleQuantite == null || nouvelleQuantite <= 0) {
            log.error("Quantité invalide : {}", nouvelleQuantite);
            throw new InvalidOperationException("Impossible de modifier une vente avec une quantité invalide", ErrorCodes.VENTE_NON_MODIFIABLE);
        }

        Vente vente = venteRepository.findByIdWithDetails(idVente).orElseThrow(() -> new EntityNotFoundException("Vente non trouvée", ErrorCodes.VENTE_NOT_FOUND));

        VenteDto venteDto = venteMapper.toDto(vente);
        if (venteDto.isProduitVendu()) {
            log.error("Vente déjà soumise, modification refusée");
            throw new InvalidOperationException("Impossible de modifier une vente déjà soumise", ErrorCodes.VENTE_NON_MODIFIABLE);
        }

        LigneVente ligneVente = ligneVenteRepository.findById(idLigVente)
                .orElseThrow(() -> new EntityNotFoundException("Ligne de vente introuvable", ErrorCodes.LIGNE_DE_VENTE_NOT_FOUND));

        Integer ancienneQuantite = ligneVente.getQuantite();
        int difference = nouvelleQuantite - ancienneQuantite;

        // Mise à jour de la quantité
        ligneVente.setQuantite(nouvelleQuantite);
        ligneVente.setTotal(nouvelleQuantite * ligneVente.getPrixUnitaire());
        ligneVenteRepository.save(ligneVente);

        // *** Mise à jour du stock réel dans l'entité Produits ***
        Produits produit = ligneVente.getProduits();
        Integer quantiteActuelle = produit.getQuantite();
        produit.setQuantite(quantiteActuelle - ancienneQuantite + nouvelleQuantite); // soustraction logique car vente
        produitsRepository.save(produit);

        // Mise à jour du stock
        StockageDto stockageDto = StockageDto.builder()
                .produitsDto(produitsMapper.toDto(ligneVente.getProduits()))
                .quantite(ligneVente.getProduits().getQuantite() - ancienneQuantite + nouvelleQuantite )
                .build();

        if (difference > 0) {
            // L'utilisateur a augmenté la quantité => sortie de stock
            stockageService.removStock(stockageDto);
        } else if (difference < 0) {
            // L'utilisateur a réduit la quantité => retour dans le stock
            stockageService.addStock(stockageDto);
        }

        // Optionnel : recalcul du total de la vente
        List<LigneVente> lignes = ligneVenteRepository.findAllByVenteId(idVente);
        int nouveauTotal = lignes.stream().mapToInt(LigneVente::getTotal).sum();
        Vente ventes = venteRepository.findById(idVente).orElseThrow();
        vente.setTotalVente(nouveauTotal);
        venteRepository.save(ventes);

        return venteMapper.toDto(ventes);
    }



    //@Override
    public VenteDto pdateQteVente(Long idVente, Long idLigVente, Integer quantite) {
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
    @Transactional
    public VenteDto modifierClient(Long idVente, Long idClient) {
        checkIdVente(idVente);
        checkIdClient(idClient);

        Vente vente = venteRepository.findById(idVente)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Vente introuvable avec l'id " + idVente,
                        ErrorCodes.VENTE_NOT_FOUND
                ));
        if (vente.getStatut() == StatutVente.VENDU) {
            log.error("Vous ne pouvez pas modifier une vente lorsqu'elle est déjà effectuée");
            throw new InvalidOperationException(
                    "Impossible de modifier une vente déjà soumise",
                    ErrorCodes.VENTE_NON_MODIFIABLE
            );
        }

        Client client = clientRepository.findById(idClient)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Aucun client avec l'id " + idClient + " trouvé",
                        ErrorCodes.CLIENT_NOT_FOUND
                ));
        // Mise à jour du client dans l'entité Vente
        vente.setClient(client);
        Vente saved = venteRepository.save(vente);

        return venteMapper.toDto(saved);
    }


    /*public VenteDto odifierClient(Long idVente, Long idClient) {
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
     */

    @Override
    @Transactional
    public VenteDto modifierProduit(Long idVente, Long idLigVente, Long idProd) {
        checkIdVente(idVente);
        checkLigneVente(idLigVente);
        checkIdProduit(idProd);

        VenteDto venteDto = checkStatusVente(idVente);

        LigneVente ligneVente = ligneVenteRepository.findById(idLigVente)
                .orElseThrow(() -> new InvalidOperationException(
                        "Aucune ligne de vente trouvée avec l'ID " + idLigVente,
                        ErrorCodes.VENTE_NON_MODIFIABLE
                ));

        Produits produit = produitsRepository.findById(idProd)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Aucun produit avec l'id " + idProd + " trouvé",
                        ErrorCodes.PRODUCT_NOT_FOUND
                ));

        List<String> errors = ProduitsValidator.validation(produitsMapper.toDto(produit));
        if (!errors.isEmpty()) {
            throw new InvalidEntity("Le produit est invalide", ErrorCodes.INVALID_PRODUCT, errors);
        }

        // Modification directe de l'entité persistée
        ligneVente.setProduits(produit);
        ligneVenteRepository.save(ligneVente);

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
        venteDto.setLigneVenteDtos(ligneVenteRepository.findAllByVenteId(idVente).stream().map(ligneVenteMapper::toDto).collect(Collectors.toSet()));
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

        return venteRepository.findById(id).map(venteMapper::toDto).orElseThrow(() ->
                new EntityNotFoundException("La vente dont l'ID est" + id + "est introuvable",
                        ErrorCodes.VENTE_NOT_FOUND));
    }

    @Override
    public void venteProduit(Long id, int quantite) {
        ProduitsDto produitDto =  produitsRepository.findById(id).map(produitsMapper::toDto).orElseThrow(() -> new EntityNotFoundException(""));

        if (produitDto.getQuantite() < quantite) {
            log.error("La quantité de produits en stock est insuffisante");
            throw new RuntimeException("Vous n'avez pas assez de produits pour effectuer ce vente. il vous reste " + produitDto.getQuantite() + " en stock");
        }

        produitDto.setQuantite(produitDto.getQuantite() - quantite);
        produitsMapper.toDto(produitsRepository.save(produitsMapper.toEntity(produitDto)));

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
                    .produitsDto(produitsMapper.toDto(ligne.getProduits()))
                    .sourceStock(SourceStock.Vente)
                    .typeStock(TypeStock.SORTIE)
                    .quantite(ligne.getQuantite())
                    .lastStockageDate(ligne.getVente().getDateVente())
                    .build();

            stockageService.removStock(stockageDto);

        });
    }
}


package com.licence.project.service.impl;


import com.licence.project.Criteria.VenteCriteria;
import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.Utils.MethodeUtils;
import com.licence.project.dto.LigneVenteDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.StockageDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.mapper.*;
import com.licence.project.models.*;
import com.licence.project.models.enumeration.SourceStock;
import com.licence.project.models.enumeration.StatutVente;
import com.licence.project.models.enumeration.TypeStock;
import com.licence.project.repository.*;
import com.licence.project.service.LogService;
import com.licence.project.service.StockageService;
import com.licence.project.service.UtilisateurService;
import com.licence.project.service.VenteService;
import com.licence.project.specification.VenteSpecification;
import com.licence.project.validator.ProduitsValidator;
import com.licence.project.validator.VenteValidator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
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
    private final UtilisateurService utilisateurService;
    private final LogService logService;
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
    @Transactional
    public String creerVente(VenteDto venteDto) {
            List<String> errorsVente = VenteValidator.validation(venteDto);
            if (!errorsVente.isEmpty()) {
                log.error("Cette vente n'est pas valide");
                throw new InvalidEntity("Cette vente n'est pas valide", ErrorCodes.INVALID_VENTE, errorsVente);
            }

            if (venteDto.getId() != null && venteDto.isProduitVendu()) { // il s'agira d'une modif si c'est le cas
                log.error("Vous ne pouvez pas modifier une vente lorsqu'elle est déjà effectuée");
                throw new InvalidOperationException("Impossible de modifier une vente lorsq'elle est déjà effectuée ",
                        ErrorCodes.VENTE_NON_MODIFIABLE);
            }

            Client client = clientRepository.findById(venteDto.getClient().getId()).orElseThrow(() ->
                    new EntityNotFoundException("Le client avec l'id " + venteDto.getClient().getId() + "est introuvable dans notres système"));

            Vente saved = venteMapper.toEntity(venteDto);
            saved.setClient(client);
            saved = venteRepository.save(saved);


            List<String> prodErors = new ArrayList<>();

            List<LigneVente> ligneVenteList = new ArrayList<>();
            Integer newQuantity;

//            venteDto.getLigneVentes().forEach(ligneVenteDto -> {
//                Produits prod = produitsRepository.findById(ligneVenteDto.getProduitsDto().getId())
//                        .orElseThrow(() -> new EntityNotFoundException("Produit non trouvé", ErrorCodes.PRODUCT_NOT_FOUND));
//
//
//                if (prod.isEmpty()) {
//                    log.error("Aucun article trouvé dans la BD avec cet ID" + ligneVenteDto.getProduitsDto().getId());
//               }
//
//                if (!prodErors.isEmpty()) {
//                    log.error("Ce Produit n'est pas valide {}", prodErors);
//                    throw new InvalidEntity("Ce produit n'est pas valide", ErrorCodes.INVALID_VENTE, prodErors);
//                }
//            });

        for(LigneVenteDto ligneVenteDto: venteDto.getLigneVentes()) {
            Produits produit = produitsRepository.findById(ligneVenteDto.getProduitsDto().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Produit non trouvé"));
            LigneVente ligneVente = ligneVenteMapper.toEntity(ligneVenteDto);

            ligneVente.setVente(saved);
            ligneVente.setProduits(produit);

            LigneVente savedLigneVente = ligneVenteRepository.save(ligneVente);
            ligneVenteList.add(savedLigneVente);

            newQuantity = produit.getQuantite() - ligneVente.getQuantite();
            produit.setQuantite(newQuantity);

            if (newQuantity < produit.getQuantiteSeuil()) {
                throw new InvalidOperationException(
                        "Sortie impossible : le stock tomberait sous le seuil critique",
                        ErrorCodes.STOCK_EN_DESSOUS_DU_SEUIL
                );
            }

            // verication  du stock du produit - modification stockage

            Stockage stock = stockageRepository.findParProduit(produit.getId());
            if(stock != null) {
                stock.setProduits(produit);

                stock.setVente(saved);
                stock.setTypeStock(TypeStock.ENTREE);
                stock.setSourceStock(SourceStock.Vente);
                stock.setQuantite(newQuantity);
                stock.setLastStockageDate(ligneVente.getProduits().getDateDernierMod());
                stockageService.addStock(stockageMapper.toDto(stock));
                stockageRepository.save(stock);
            }
        }

            VenteDto savedDto = venteMapper.toDto(saved);
            savedDto.setLigneVentes(new HashSet<>(ligneVenteMapper.toDto(ligneVenteList)));
            savedDto.setClient(venteDto.getClient());
            venteDto.setStatut(StatutVente.VENDU);
            logService.logAction("Ventes de produits","Vente","Table Vente", utilisateurService.getCurrentUser());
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
            log.error("Le statut de la vente est null");
            throw  new InvalidOperationException("Impossible de modifier le status d'une vente dont l'ID est null ", ErrorCodes.VENTE_NON_MODIFIABLE);
        }

        VenteDto ventedto = obtenirId(idVente);
        if(ventedto.isProduitVendu()){
            log.error("Vous ne pouvez pas modifier une vente lorsqu'elle est déjà soumise");
            throw  new InvalidOperationException("Impossible de modifier une vente lorsqu'elle est déjà soumise ", ErrorCodes.VENTE_NON_MODIFIABLE);
        }
        VenteDto dto = checkStatusVente(idVente);
        ventedto.setStatut(statutVente);
        logService.logAction("Modification du status de vente","Modification","Table Vente", utilisateurService.getCurrentUser());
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

        Produits produit = ligneVente.getProduits();
        Integer quantiteActuelle = produit.getQuantite();
        produit.setQuantite(quantiteActuelle - ancienneQuantite + nouvelleQuantite); // soustraction logique car vente
        produitsRepository.save(produit);

        StockageDto stockageDto = StockageDto.builder()
                .produits(produitsMapper.toDto(ligneVente.getProduits()))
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
                    ErrorCodes.VENTE_NON_MODIFIABLE);
        }

        Client client = clientRepository.findById(idClient)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Aucun client avec l'id " + idClient + " trouvé",
                        ErrorCodes.CLIENT_NOT_FOUND
                ));
        vente.setClient(client);
        Vente saved = venteRepository.save(vente);

        return venteMapper.toDto(saved);
    }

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
    public VenteDto updateVente(VenteDto venteDto) {
        checkIdVente(venteDto.getId());

        Vente vente = venteRepository.findByIdWithDetails(venteDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Vente non trouvée", ErrorCodes.VENTE_NOT_FOUND));

        if (StatutVente.VENDU.equals(vente.getStatut())) {
            log.error("Vous ne pouvez pas modifier une vente lorsqu'elle est déjà soumise");
            throw new InvalidOperationException("Vente déjà soumise", ErrorCodes.VENTE_NON_MODIFIABLE);
        }

        if (venteDto.getStatut() != null) {
            vente.setStatut(venteDto.getStatut());
        }

        if (venteDto.getClient() != null) {
            Client client = clientRepository.findById(venteDto.getClient().getId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Aucun client avec l'id " + venteDto.getClient().getId(),
                            ErrorCodes.CLIENT_NOT_FOUND
                    ));
            vente.setClient(client);
        }

        if (venteDto.getLigneVentes() != null && !venteDto.getLigneVentes().isEmpty()) {
            Set<LigneVente> lignesExistantes = vente.getLigneVentes();
            Map<Long, LigneVente> mapLignesExistantes = lignesExistantes.stream()
                    .collect(Collectors.toMap(LigneVente::getId, lv -> lv));

            for (LigneVenteDto ligneDto : venteDto.getLigneVentes()) {
                if (ligneDto.getId() == null) continue;

                LigneVente ligne = mapLignesExistantes.get(ligneDto.getId());
                if (ligne == null) continue;

                Produits nouveauProduit = produitsRepository.findById(ligneDto.getProduitsDto().getId())
                        .orElseThrow(() -> new EntityNotFoundException(
                                "Produit introuvable", ErrorCodes.PRODUCT_NOT_FOUND
                        ));

                // Validation produit
                List<String> errors = ProduitsValidator.validation(produitsMapper.toDto(nouveauProduit));
                if (!errors.isEmpty()) {
                    throw new InvalidEntity("Produit invalide", ErrorCodes.INVALID_PRODUCT, errors);
                }

                // Stock
                Integer ancienneQuantite = ligne.getQuantite();
                Integer nouvelleQuantite = ligneDto.getQuantite();

                if (nouvelleQuantite == null || nouvelleQuantite <= 0) {
                    throw new InvalidOperationException("Quantité invalide", ErrorCodes.VENTE_NON_MODIFIABLE);
                }

                int diff = nouvelleQuantite - ancienneQuantite;

                ligne.setQuantite(nouvelleQuantite);
                ligne.setPrixUnitaire(ligneDto.getPrixUnitaire());
                ligne.setTotal(ligneDto.getPrixUnitaire() * nouvelleQuantite);
                ligne.setProduits(nouveauProduit);

                Produits produit = ligne.getProduits();
                produit.setQuantite(produit.getQuantite() - ancienneQuantite + nouvelleQuantite);
                produitsRepository.save(produit);

                StockageDto stockageDto = StockageDto.builder()
                        .produits(produitsMapper.toDto(produit))
                        .quantite(produit.getQuantite())
                        .build();

                if (diff > 0) {
                    stockageService.removStock(stockageDto);
                } else if (diff < 0) {
                    stockageService.addStock(stockageDto);
                }

                ligneVenteRepository.save(ligne);
            }
        }
        List<LigneVente> lignesMaj = ligneVenteRepository.findAllByVenteId(vente.getId());
        int nouveauTotal = lignesMaj.stream().mapToInt(LigneVente::getTotal).sum();
        vente.setTotalVente(nouveauTotal);

        logService.logAction("Modification vente", "Modification", "Table Vente", utilisateurService.getCurrentUser());
        return venteMapper.toDto(venteRepository.save(vente));
    }


    @Override
    public VenteDto obtenirId(Long id) {
        if (id == null) {
            log.error("Vente introvable");
            return null;
        }

        VenteDto venteDto = venteRepository.findById(id).map(venteMapper::toDto).orElseThrow(() ->
                new EntityNotFoundException("La vente dont l'ID est" + id + "est introuvable",
                        ErrorCodes.VENTE_NOT_FOUND));
        List<LigneVenteDto> ligneVenteDtos = findAllLigneVenteByVente(venteDto.getId());

        venteDto.setLigneVentes(ligneVenteDtos.stream().collect(Collectors.toSet()));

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
        venteDto.setLigneVentes(ligneVenteRepository.findAllByVenteId(idVente).stream().map(ligneVenteMapper::toDto).collect(Collectors.toSet()));
        return venteDto;
    }

    @Override
    public List<LigneVenteDto> findAllLigneVenteByVente(Long idVente) {
        return ligneVenteRepository.findAllByVenteId(idVente)
                .stream().map(ligneVenteMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<VenteDto> findVenteByCriteria(VenteCriteria criteria) {
        Pageable p = MethodeUtils.findAllByCriteria(criteria.getClassement(), criteria.getTypeClassement(), criteria.getLimite(), criteria);
        System.out.println("page"+ p);
        return venteMapper.toDto(
                venteRepository.findAll(VenteSpecification.getSpecification(criteria), p).getContent());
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
            throw new InvalidOperationException("Impossible de modifier le statut d'une vente lorsq'elle est déjà livrée " + venDto.getClient().getId() + " n'est trouvé dans notre système", ErrorCodes.COMMANDE_NON_MODIFIABLE);
        }
        return venDto;
    }

    private void updateStockage(Long idVente) {
        List<LigneVente> ligneVentes = ligneVenteRepository.findAllById(Collections.singleton(idVente));
        ligneVentes.forEach(ligne -> {
            StockageDto stockageDto = StockageDto.builder()
                    .produits(produitsMapper.toDto(ligne.getProduits()))
                    .sourceStock(SourceStock.Vente)
                    .typeStock(TypeStock.SORTIE)
                    .quantite(ligne.getQuantite())
                    .lastStockageDate(ligne.getVente().getDateVente())
                    .build();

            stockageService.removStock(stockageDto);

        });
    }
}


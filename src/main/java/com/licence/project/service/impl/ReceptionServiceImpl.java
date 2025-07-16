package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.dto.ProduitRecuDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.ReceptionDto;
import com.licence.project.dto.StockageDto;
import com.licence.project.mapper.ProduitsMapper;
import com.licence.project.mapper.ProduitsRecuMapper;
import com.licence.project.mapper.ReceptionMapper;
import com.licence.project.mapper.StockageMapper;
import com.licence.project.models.*;
import com.licence.project.models.enumeration.SourceStock;
import com.licence.project.models.enumeration.TypeStock;
import com.licence.project.repository.*;
import com.licence.project.service.LogService;
import com.licence.project.service.ReceptionService;
import com.licence.project.service.StockageService;
import com.licence.project.service.UtilisateurService;
import com.licence.project.validator.ReceptionValidator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Transactional
@Slf4j
@Service
@RequiredArgsConstructor
public class ReceptionServiceImpl implements ReceptionService {

    private final ReceptionRepository receptionRepository;
    private final ReceptionMapper receptionMapper;
    private final ProduitsRecuRepository produitsRecuRepository;
    private final ProduitsRepository produitsRepository;
    private final ProduitsRecuMapper produitsRecuMapper;
    private final StockageService stockageService;
    private final FournisseurRepository fournisseurRepository;
    private final ProduitsMapper produitsMapper;
    private final StockageRepository stockageRepository;
    private final StockageMapper stockageMapper;
    private final LogService logService;
    private final UtilisateurService utilisateurService;
    private final LogRepository logRepository;

    @Override
    public List<ReceptionDto> receptionList() {
        return this.receptionRepository
                .findAll().stream().map(this.receptionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteCmd(Long id) {
        if (id == null) {
            throw new InvalidOperationException("Reception avec l'ID null est introuvable");
        }
        this.receptionRepository.deleteById(id);
    }

    @Override
    public ReceptionDto creer(ReceptionDto receptionDto) {

        List<String> errors = ReceptionValidator.validation(receptionDto);
        if (!errors.isEmpty()) {
            log.error("Reception invalide {} ", receptionDto);
            throw new InvalidEntity("Cette reception est invalide", ErrorCodes.INVALID_RECEPTION, errors);
        }



        Fournisseur fournisseur = fournisseurRepository.findById(receptionDto.getFournisseur().getId())
                .orElseThrow(() -> new EntityNotFoundException("Fournisseur non trouvé !", ErrorCodes.FOURNISSEUR_NOT_FOUND));




        Reception savedReception = receptionMapper.toEntity(receptionDto);

        savedReception.setFournisseur(fournisseur);

        savedReception = receptionRepository.save(savedReception);



        List<ProduitsRecu> produitRecuList = new ArrayList<>();


        ProduitsRecu produitRecu;
        Integer newProductQuantity;

        for (ProduitRecuDto produitRecuDto : receptionDto.getProduitRecuDtos()) {

            Produits produit = produitsRepository.findById(produitRecuDto.getProduits().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Produit non trouvé", ErrorCodes.PRODUCT_NOT_FOUND));

            produitRecu = produitsRecuMapper.toEntity(produitRecuDto);

            produitRecu.setReception(savedReception);

            produitRecu.setProduits(produit);

            ProduitsRecu savedProduitRecu = produitsRecuRepository.save(produitRecu);

            produitRecuList.add(savedProduitRecu);


            newProductQuantity = produit.getQuantite() + produitRecu.getQuantite();

            produit.setQuantite(newProductQuantity);



            // verication  du stock du produit - modification stockage

            Stockage stock = stockageRepository.findParProduit(produit.getId());
            if(stock != null) {
                stock.setProduits(produit);

                stock.setReception(savedReception);
                stock.setTypeStock(TypeStock.ENTREE);
                stock.setSourceStock(SourceStock.Fournisseur);
                stock.setQuantite(newProductQuantity);
                stock.setLastStockageDate(produitRecu.getProduits().getDateDernierMod());
                stockageService.addStock(stockageMapper.toDto(stock));
                stockageRepository.save(stock);
            }

        }

        ReceptionDto savedDto = receptionMapper.toDto(savedReception);
        savedDto.setProduitRecuDtos(new HashSet<>(produitsRecuMapper.toDto(produitRecuList)));
        savedDto.setFournisseur(receptionDto.getFournisseur());

        Log loggeur = logService.logAction("Enregistrement d'une reception", "Creation", "Table Reception", utilisateurService.getCurrentUser());
        logRepository.save(loggeur);
        return savedDto;
    }



    @Override
    public ReceptionDto addProdToReception(Long idRecep, ProduitRecuDto produitRecuDto) {
        // Récupérer la réception
        ReceptionDto reception = obtenirId(idRecep);


        // Vérifier si le produit existe déjà dans cette réception
        if (produitsRecuRepository.existsByReceptionAndProduit(idRecep, produitRecuDto.getProduits().getId())) {
            throw new InvalidOperationException("Ce produit est déjà présent dans cette réception");
        }

        // Récupérer le produit
        Produits produit = produitsRepository.findById(produitRecuDto.getProduits().getId())
                .orElseThrow(() -> new EntityNotFoundException("Produit non trouvé"));

        // Créer le nouveau produit reçu
        ProduitsRecu nouveauProduitRecu = new ProduitsRecu();
        nouveauProduitRecu.setProduits(produit);
        nouveauProduitRecu.setQuantite(produitRecuDto.getQuantite());
        nouveauProduitRecu.setDateRecep(produitRecuDto.getDateRecep() != null ?
                produitRecuDto.getDateRecep() : LocalDateTime.now());
        nouveauProduitRecu.setReception(receptionMapper.toEntity(reception));
        produitsRecuRepository.save(nouveauProduitRecu);

        //Je dois Mettre à jour le stock du produit
        updateStockagePourProduitAjoute(nouveauProduitRecu);

        return reception;
    }

    @Override
    public String removeProdToReception(Long idRecep, Long prodId) {

        if(idRecep == null) {
            log.error("L'ID de la reception est null");
            throw new InvalidOperationException("Impossible de retirer un produit dans une reception dont l'ID est null " + idRecep, ErrorCodes.RECEPTION_NON_MODIFIABLE);
        }
          if(prodId == null) {
              log.error("L'ID du produit est null");
              throw new InvalidOperationException("Impossible de supprimer un produit dont l'ID est null " + prodId, ErrorCodes.PRODUCT_NOT_FOUND);
          }

        Reception reception = receptionRepository.findById(idRecep)
                .orElseThrow(() -> new EntityNotFoundException(
                        "La réception dont l'ID est " + idRecep + " est introuvable",
                        ErrorCodes.RECEPTION_NOT_FOUND
                ));

        Produits produit = produitsRepository.findById(prodId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Le produit dont l'ID est " + prodId + " est introuvable",
                        ErrorCodes.PRODUCT_NOT_FOUND
                ));
        ProduitsRecu produitsRecu = produitsRecuRepository.findByProduitsAndReception(produit, reception)
                .orElseThrow(() -> new InvalidOperationException(
                        "Ce produit n'est pas lié à cette réception",
                        ErrorCodes.RECEPTION_NON_MODIFIABLE
                ));

        Integer quantiteRetiree = produitsRecu.getQuantite();

        // ajout d'un mouvement negatif
        StockageDto correction = new StockageDto();
        correction.setProduits(produitsMapper.toDto(produit));
        correction.setQuantite(quantiteRetiree);
        stockageService.movCorrection(correction);

        // Mise à jour de la quantité globale du stock du produit
        Integer nouvelleQuantite = (produit.getQuantite() != null ? produit.getQuantite() : 0) - quantiteRetiree;
        produit.setQuantite(nouvelleQuantite);
        produitsRepository.save(produit); // Sauvegarde la modification
        produitsRecuRepository.delete(produitsRecu);

        return "supression effectuée avec succès";
    }

    @Override
    public ReceptionDto updateQtProdToRecep(Long idRecep, Long prodId, Integer newQte) {
        if (idRecep == null) {
            log.error("L'ID de la reception est nulle");
            throw new InvalidOperationException("Impossible de modifier la quantite d'un produit dont l'ID est null " + idRecep, ErrorCodes.RECEPTION_NON_MODIFIABLE);
        }

            Reception reception = receptionRepository.findById(idRecep)
                    .orElseThrow(() -> new EntityNotFoundException("Réception non trouvée", ErrorCodes.RECEPTION_NOT_FOUND));

            Optional<ProduitsRecu> prodOpt = produitsRecuRepository.findById(prodId);
            if(!prodOpt.isPresent()) {
                log.error("Le produit dont vous voulez modifier sa quantité est introuvable");
                throw new InvalidOperationException("Produit introuvable", ErrorCodes.PRODUCT_NOT_FOUND);
            }

        if(newQte == null) {
            log.error("La quantité est null");
            throw new InvalidOperationException("Impossible de modifier une vente avec une quantite nulle ", ErrorCodes.RECEPTION_NON_MODIFIABLE);
        }

            ProduitsRecu produitRecu = prodOpt.get();
            produitsRecuRepository.save(produitRecu);

           Optional<Produits> pr = produitsRepository.findById(produitRecu.getProduits().getId());
           if(!pr.isPresent()) {
               throw new EntityNotFoundException("Aucun produit n'a été trouvée avec l'ID " + produitRecu.getProduits().getId(), ErrorCodes.PRODUCT_NOT_FOUND);
           }

        int oldQuantity = produitRecu.getQuantite();
        int difference = newQte - oldQuantity;
        produitRecu.setQuantite(newQte);

        produitsRecuRepository.save(produitRecu);

       /* Produits prod = pr.get();
        prod.setQuantite(newQte);
        produitsRepository.save(prod);
        */
            // stock pas encore mis à jour apres la modification de la quantité d'un produit
        StockageDto correction = new StockageDto();
        correction.setProduits(produitsMapper.toDto(produitRecu.getProduits()));
        correction.setQuantite(difference);
        if (difference > 0) {
            stockageService.addCorrection(correction);
        } else if (difference < 0) {
            stockageService.movCorrection(correction);
        }
        return receptionMapper.toDto(receptionRepository.save(reception));
    }

    @Override
    public ReceptionDto obtenirId(Long id) {

        if (id == null) {
            log.error("Reception introuvable");
            return null;
        }
        return receptionRepository.findById(id).map(receptionMapper::toDto).orElseThrow(() ->
                new EntityNotFoundException("La reception dont l'id est" + id + "est introuvable", ErrorCodes.RECEPTION_NOT_FOUND));
      }

    private void updateStockage(Long idRecept) {
        List<ProduitsRecu> prodRecu = produitsRecuRepository.findAllPrduitsById(idRecept);
        prodRecu.forEach(prod -> {
            StockageDto stockageDto = StockageDto.builder()
                    .produits(produitsMapper.toDto(prod.getProduits()))
                    .sourceStock(SourceStock.Fournisseur)
                    .typeStock(TypeStock.ENTREE)
                    .quantite(prod.getQuantite())
                    .lastStockageDate(prod.getProduits().getDateDernierMod())
                    .build();
            stockageService.addStock(stockageDto);
        });
    }

    private void updateStockagePourProduitAjoute(ProduitsRecu produitRecu) {
        StockageDto stockageDto = StockageDto.builder()
                .produits(produitsMapper.toDto(produitRecu.getProduits()))
                .sourceStock(SourceStock.Fournisseur)
                .typeStock(TypeStock.ENTREE)
                .quantite(produitRecu.getQuantite())
                .lastStockageDate(LocalDateTime.now())
                .build();

        stockageService.addStock(stockageDto);
    }
}

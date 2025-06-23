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
import com.licence.project.models.Fournisseur;
import com.licence.project.models.Produits;
import com.licence.project.models.ProduitsRecu;
import com.licence.project.models.Reception;
import com.licence.project.models.enumeration.SourceStock;
import com.licence.project.models.enumeration.TypeStock;
import com.licence.project.repository.*;
import com.licence.project.service.ReceptionService;
import com.licence.project.service.StockageService;
import com.licence.project.validator.ReceptionValidator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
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
        // Validation des données
        List<String> errors = ReceptionValidator.validation(receptionDto);
        if (!errors.isEmpty()) {
            log.error("Reception invalide {} ", receptionDto);
            throw new InvalidEntity("Cette reception est invalide", ErrorCodes.INVALID_RECEPTION, errors);
        }

        // Sauvegarde de la réception sans le fournisseur pour éviter les problèmes de cascade
        Reception savedReception = receptionRepository.save(receptionMapper.toEntity(receptionDto));

        // Récupération et association avec le fournisseur
        Fournisseur fournisseur = fournisseurRepository.findById(receptionDto.getFournisseurDto().getId())
                .orElseThrow(() -> new EntityNotFoundException("Fournisseur non trouvé !", ErrorCodes.FOURNISSEUR_NOT_FOUND));
        savedReception.setFournisseur(fournisseur);

        // Re-sauvegarde de la réception avec le fournisseur lié
        savedReception = receptionRepository.save(savedReception);

        // Liste pour les ProduitRecuDto à retourner
        Set<ProduitRecuDto> savedProduitRecuDtos = new HashSet<>();

        // Sauvegarde des ProduitsRecu et construction des DTO
        ProduitsRecu produitRecu = null;
        Integer quantitySaved = null;
        for (ProduitRecuDto produitRecuDto : receptionDto.getProduitRecuDtos()) {
            produitRecu = produitsRecuMapper.toEntity(produitRecuDto);
            produitRecu.setReception(savedReception);

            // Charger le produit depuis la base à partir de l'ID fourni dans le DTO
            Produits produit = produitsRepository.findById(produitRecuDto.getProduitsDto().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Produit non trouvé"));
            produitRecu.setProduits(produit);

            ProduitsRecu savedProduitRecu = produitsRecuRepository.save(produitRecu);

            ProduitRecuDto savedDto = produitsRecuMapper.toDto(savedProduitRecu);

            // Forcer l'ajout de l'ID du produit dans le DTO (au cas où le mapper ne le fait pas)
            ProduitsDto produitsDto = new ProduitsDto();
            produitsDto.setId(produit.getId());
            savedDto.setProduitsDto(produitsDto);
            savedProduitRecuDtos.add(savedDto);

            int oldQuantity = produit.getQuantite();
            quantitySaved = oldQuantity + produitRecu.getQuantite();
            produit.setQuantite(quantitySaved);

            StockageDto stockageDto = new StockageDto();
            stockageDto.setProduitsDto(savedDto.getProduitsDto());
            stockageDto.setReceptionDto(receptionDto);
            stockageDto.setTypeStock(TypeStock.ENTREE);
            stockageDto.setSourceStock(SourceStock.Fournisseur);
            stockageDto.setQuantite(quantitySaved);
            stockageDto.setLastStockageDate(produitRecu.getProduits().getDateDernierMod());
            stockageService.addStock(stockageDto);
            stockageRepository.save(stockageMapper.toEntity(stockageDto));
        }
        // Construction du ReceptionDto final à retourner
        ReceptionDto savedDto = receptionMapper.toDto(savedReception);
        savedDto.setProduitRecuDtos(savedProduitRecuDtos);
        savedDto.setFournisseurDto(receptionDto.getFournisseurDto());

        // Mise à jour du stockage

        return savedDto;
    }



    @Override
    public ReceptionDto addProdToReception(Long idRecep, ProduitRecuDto produitRecuDto) {
        // Récupérer la réception
        ReceptionDto reception = obtenirId(idRecep);


        // Vérifier si le produit existe déjà dans cette réception
        if (produitsRecuRepository.existsByReceptionAndProduit(idRecep, produitRecuDto.getProduitsDto().getId())) {
            throw new InvalidOperationException("Ce produit est déjà présent dans cette réception");
        }

        // Récupérer le produit
        Produits produit = produitsRepository.findById(produitRecuDto.getProduitsDto().getId())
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
        correction.setProduitsDto(produitsMapper.toDto(produit));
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
        correction.setProduitsDto(produitsMapper.toDto(produitRecu.getProduits()));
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
                    .produitsDto(produitsMapper.toDto(prod.getProduits()))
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
                .produitsDto(produitsMapper.toDto(produitRecu.getProduits()))
                .sourceStock(SourceStock.Fournisseur)
                .typeStock(TypeStock.ENTREE)
                .quantite(produitRecu.getQuantite())
                .lastStockageDate(LocalDateTime.now())
                .build();

        stockageService.addStock(stockageDto);
    }
}

package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.dto.ProduitRecuDto;
import com.licence.project.dto.ReceptionDto;
import com.licence.project.dto.StockageDto;
import com.licence.project.mapper.ProduitsRecuMapper;
import com.licence.project.mapper.ReceptionMapper;
import com.licence.project.models.*;
import com.licence.project.repository.ProduitsRecuRepository;
import com.licence.project.repository.ProduitsRepository;
import com.licence.project.repository.ReceptionRepository;
import com.licence.project.service.ReceptionService;
import com.licence.project.service.StockageService;
import com.licence.project.validator.ReceptionValidator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Transactional
@Slf4j
@RequiredArgsConstructor
public class ReceptionServiceImpl implements ReceptionService {

    private final ReceptionRepository receptionRepository;
    private final ReceptionMapper receptionMapper;
    private final ProduitsRecuRepository produitsRecuRepository;
    private final ProduitsRepository produitsRepository;
    private ReceptionValidator receptionValidator;
    private final ProduitsRecuMapper produitsRecuMapper;
    private StockageService stockageService;

    @Override
    public List<ReceptionDto> receptionList() {
        return this.receptionRepository
                .findAll().stream().map(this.receptionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteCmd(Long id) {
        if (id == null) {
            log.error("Reception introuvable");
            return;
        }
        this.receptionRepository.deleteById(id);
    }

    @Override
    public ReceptionDto creer(ReceptionDto receptionDto) {

        List<String> errors = this.receptionValidator.validation(receptionDto);
        if (!errors.isEmpty()) {
            log.error("Reception invalide {} ", receptionDto);
            throw new InvalidEntity("Cetter reception est invalide", ErrorCodes.INVALID_RECEPTION, errors);
        }
          Reception savedReception =  receptionRepository.save(receptionMapper.toEntity(receptionDto));



        for (ProduitRecuDto produitRecuDto : receptionDto.getProduitRecuDtos()) {
            ProduitsRecu produitRecu = produitsRecuMapper.toEntity(produitRecuDto);
            produitRecu.setReception(savedReception);
            produitsRecuRepository.save(produitRecu);
        }
        ReceptionDto save = receptionMapper.toDto(savedReception);
        updateStockage(receptionDto.getId());
        return save;
    }

    @Override
    public ReceptionDto addProdToReception(Long idRecep, ProduitRecuDto produitRecuDto) {
        // Récupérer la réception
        ReceptionDto reception = obtenirId(idRecep);


        // Vérifier si le produit existe déjà dans cette réception
        boolean produitDejaPresent = reception.getProduitRecuDtos().stream()
                .anyMatch(pr -> pr.getProduitsDto().getId().equals(produitRecuDto.getProduitsDto().getId()));

        if (produitDejaPresent) {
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

        // Sauvegarder le produit reçu
        produitsRecuRepository.save(nouveauProduitRecu);

        //Je dois Mettre à jour le stock du produit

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

          Optional<Reception> opReception = receptionRepository.findById(idRecep);
          if(!opReception.isPresent()) {
              log.error("Reception Introuvable");
              throw new EntityNotFoundException("La reception dont l'ID est " + idRecep + " est introuvable", ErrorCodes.RECEPTION_NOT_FOUND);
          }
          Reception reception = opReception.get();

          Optional<Produits> opProd = produitsRepository.findById(prodId);
            if(!opProd.isPresent()) {
                log.error("Produit introuvable");
                throw new EntityNotFoundException("Le Produit dont l'ID est " + idRecep + " est introuvable", ErrorCodes.RECEPTION_NON_MODIFIABLE);
            }
            Produits produits = opProd.get();

          Optional<ProduitsRecu> produitsRecuOp = produitsRecuRepository.findByProduitsAndReception(produits, reception);
          if(!produitsRecuOp.isPresent()) {
              log.error("Impossible de supprimer ce produit");
          }
          ProduitsRecu produitsRecu = produitsRecuOp.get();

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

            Produits prod = pr.get();
            prod.setQuantite(newQte);
            produitsRepository.save(prod);
        return receptionMapper.toDto(receptionRepository.save(reception));
    }

    @Override
    public ReceptionDto obtenirId(Long id) {

        if (id == null) {
            log.error("Reception introuvable");
            return null;
        }
        Optional<Reception> opRecpt = this.receptionRepository.findById(id);
        ReceptionDto opReceptBD = this.receptionMapper.toDto(opRecpt.get());
        return Optional.of(opReceptBD).orElseThrow(() ->
                new EntityNotFoundException("La reception dont l'id est" + id + "est introuvable", ErrorCodes.RECEPTION_NOT_FOUND));
    }

    private void updateStockage(Long idRecept) {

        List<ProduitsRecu> prodRecu = produitsRecuRepository.findAllPrduitsById(idRecept);
        prodRecu.forEach(prod -> {
            StockageDto stockageDto = StockageDto.builder()
                    .sourceStock(SourceStock.Fournisseur)
                    .typeStock(TypeStock.ENTREE)
                    .quantite(prod.getQuantite())
                    .lastStockageDate(prod.getProduits().getDateDernierMod())
                    .build();

            stockageService.removStock(stockageDto);
        });
    }

    /*
    ProduitRecu produitASupprimer = reception.getProduitRecus().stream()
                    .filter(pr -> pr.getProduit().getId().equals(produitId))
                    .findFirst()
                    .orElseThrow(() -> new EntityNotFoundException("Produit non trouvé dans cette réception"));

                    // Restaurer le stock du produit (soustraire la quantité reçue)
            Produits produit = produitASupprimer.getProduit();
            produit.setQuantite(produit.getQuantite() - produitASupprimer.getQuantite());
            produitsRepository.save(produit);

     */


}

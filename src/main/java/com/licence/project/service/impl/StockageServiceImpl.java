package com.licence.project.service.impl;

import com.licence.project.Criteria.StockCriteria;
import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Utils.MethodeUtils;
import com.licence.project.dto.StockageDto;
import com.licence.project.mapper.StockageMapper;
import com.licence.project.models.Produits;
import com.licence.project.models.Stockage;
import com.licence.project.models.enumeration.TypeStock;
import com.licence.project.repository.LigneVenteRepository;
import com.licence.project.repository.ProduitsRepository;
import com.licence.project.repository.StockageRepository;
import com.licence.project.service.ProduitService;
import com.licence.project.service.StockageService;
import com.licence.project.specification.StockSpecification;
import com.licence.project.validator.StockageValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class StockageServiceImpl implements StockageService {
    private final StockageRepository stockageRepository;
    private final StockageMapper stockageMapper;
    private final ProduitService produitService;
    private final ProduitsRepository produitsRepository;
    private final LigneVenteRepository ligneVenteRepository;

    @Override
    public List<StockageDto> stockageList() {
        return stockageRepository.findAll()
                .stream().map(stockageMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public StockageDto getByQuantite(Integer quantite) {
        if(quantite == null){
            log.error("Stock introuvble");
            return null;
        }
        return stockageRepository.findByQuantite(quantite)
                .map(stockageMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("Le stock ayant pour quantite " + quantite + " est introuvable", ErrorCodes.STOCK_NOT_FOUND));
    }
    @Override
    public StockageDto addStock(StockageDto stockageDto) {
        return entreeStock(stockageDto, TypeStock.ENTREE);
    }

    @Override
    public StockageDto removStock(StockageDto stockageDto) {
       return sortieStock(stockageDto, TypeStock.SORTIE);
    }

    @Override
    public StockageDto addCorrection(StockageDto stockageDto) {
        return entreeStock(stockageDto, TypeStock.CORRECT_PLUS);
    }

    @Override
    public StockageDto movCorrection(StockageDto stockageDto) {
        return sortieStock(stockageDto, TypeStock.CORRECT_MOINS);
    }

    @Override
    public BigInteger stockProduit(Long idProd) {
        if(idProd == null){
            log.warn("Le produit est null");
            return BigInteger.valueOf(-1);
        }
        produitService.abtenirId(idProd);
        return stockageRepository.stockProduits(idProd);
    }

    @Override
    public StockageDto obtenirId(Long id) {
        if(id == null){
            log.error("Stock Introuvable");
            return null;
        }

        return stockageRepository.findById(id).map(stockageMapper::toDto).orElseThrow(()->
                new EntityNotFoundException("Le Stock dont l'id est " + id + "est introuvable dans la base de données", ErrorCodes.FOURNISSEUR_NOT_FOUND));
     }

    @Override
    public List<StockageDto> stockageProduit(Long idProd) {
        return stockageRepository.findAllParProduitId(idProd).stream().map(stockageMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Stockage findByProduits(Produits produits) {
        return stockageRepository.findByProduits(produits)
                .orElseThrow(() -> new EntityNotFoundException("ce produit est introuvable dans la base de données", ErrorCodes.PRODUCT_NOT_FOUND));
    }

    @Override
    public Stockage fineProduitOrCreatStock(Produits produits) {
        Stockage stockage = new Stockage();
        stockage.setProduits(produits);
        stockage.setQuantite(0);
        return stockageRepository.findByProduits(produits).orElseGet(() -> stockageRepository.save(stockage));
    }

    @Override
    public List<StockageDto> findByCriteria(StockCriteria criteria) {
        Pageable p = MethodeUtils.findAllByCriteria(criteria.getClassement(), criteria.getTypeClassement(), criteria.getLimite(), criteria);
        return stockageMapper.toDto(
                stockageRepository.findAll(StockSpecification.getSpecification(criteria), p).getContent());
    }

    private StockageDto entreeStock (StockageDto stockageDto ,TypeStock typeStock){
        List<String> errorStock = StockageValidator.validation(stockageDto);
        if(!errorStock.isEmpty()) {
            log.error("Ce stock est invalide {}", stockageDto);
            throw new InvalidEntity("Ce stock n'est pas valide", ErrorCodes.INVALID_STOCK, errorStock);
        }
        stockageDto.setQuantite(Math.abs(stockageDto.getQuantite()));
        stockageDto.setTypeStock(typeStock);

      //  mettreAJourQuantiteProduit(stockageDto.getProduitsDto().getId());
        return stockageMapper.toDto(stockageRepository.save(stockageMapper.toEntity(stockageDto)));
    }

    private StockageDto sortieStock(StockageDto stockageDto, TypeStock typeStock) {
        List<String> errorStock = StockageValidator.validation(stockageDto);
        if (!errorStock.isEmpty()) {
            log.error("Ce stock est invalide {}", stockageDto);
            throw new InvalidEntity("Ce stock n'est pas valide", ErrorCodes.INVALID_STOCK, errorStock);
        }

        Long idProduit = stockageDto.getProduits().getId();
        BigInteger stockActuel = stockageRepository.stockProduits(idProduit);

        Produits produit = produitsRepository.findById(idProduit)
                .orElseThrow(() -> new EntityNotFoundException("Produit introuvable", ErrorCodes.PRODUCT_NOT_FOUND));


        stockageDto.setQuantite(Math.abs(stockageDto.getQuantite()));
        stockageDto.setTypeStock(typeStock);
        Stockage stockage = stockageMapper.toEntity(stockageDto);
        Stockage saved = stockageRepository.save(stockage);


        return stockageMapper.toDto(saved);
    }

   /* private void mettreAJourQuantiteProduit(Long idProduit) {
        BigInteger quantite = stockageRepository.stockProduits(idProduit);
        Produits produit = produitsRepository.findById(idProduit)
                .orElseThrow(() -> new EntityNotFoundException("Produit non trouvé", ErrorCodes.PRODUCT_NOT_FOUND));
        produit.setQuantite(quantite != null ? quantite.intValue() : 0);
        produitsRepository.save(produit);
    }
    */


}

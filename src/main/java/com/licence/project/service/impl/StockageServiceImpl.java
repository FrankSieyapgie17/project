package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.dto.StockageDto;
import com.licence.project.mapper.ProduitRecuMapper;
import com.licence.project.mapper.ProduitsMapper;
import com.licence.project.mapper.StockageMapper;
import com.licence.project.models.Produits;
import com.licence.project.models.Stockage;
import com.licence.project.models.TypeStock;
import com.licence.project.repository.ProduitsRecuRepository;
import com.licence.project.repository.ProduitsRepository;
import com.licence.project.repository.StockageRepository;
import com.licence.project.service.ProduitService;
import com.licence.project.service.StockageService;
import com.licence.project.validator.StockageValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
public class StockageServiceImpl implements StockageService {
    private final StockageRepository stockageRepository;
    private final StockageValidator stockageValidator;
    private final StockageMapper stockageMapper;
    private ProduitService produitService;
    private final ProduitsRecuRepository produitsRecuRepository;
    private final ProduitsRepository produitsRepository;
    private final ProduitsMapper produitsMapper;
    private final ProduitRecuMapper produitRecuMapper;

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
        Optional<Stockage> opStock = stockageRepository.findByQuantite(quantite);
        StockageDto opStockDto = stockageMapper.toDto(opStock.get());
        return Optional.of(opStockDto).
                orElseThrow(()->
                        new EntityNotFoundException("le Stock ayant pour quantité " + quantite + " est introuvable", ErrorCodes.FOURNISSEUR_NOT_FOUND));
    }
    @Override
    public StockageDto addStock(StockageDto stockageDto) {
        return entreeStock(stockageDto, TypeStock.ENTREE);

       /* Optional<Stockage> opStock = stockageRepository.findById(stockId);
        StockageDto opStockDto = stockageMapper.toDto(opStock.get());
        Optional.of(opStockDto).orElseThrow(()-> new EntityNotFoundException(""));

        Optional<Produits> opProd = produitsRepository.findById(stockId);
        ProduitsDto opProdDto = produitsMapper.toDto(opProd.get());

        Optional.of(opProdDto).orElseThrow(()-> new EntityNotFoundException(""));

        opProdDto.setQuantite(opProdDto.getQuantite() - quantite);
        produitsMapper.toDto(produitsRepository.save(produitsMapper.toEntity(opProdDto)));
        */

    }

    @Override
    public StockageDto removStock(StockageDto stockageDto) {
       return sortieStock(stockageDto, TypeStock.SORTIE);
    }

    @Override
    public StockageDto addCorrection(StockageDto stockageDto) {

        return entreeStock(stockageDto, TypeStock.CORERECT_PLUS);
    }

    @Override
    public StockageDto movCorrection(StockageDto stockageDto) {
        return null;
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
        Optional<Stockage> optional = stockageRepository.findById(id);
        StockageDto stockageDto = stockageMapper.toDto(optional.get());
        return Optional.of(stockageDto).orElseThrow(()->
                new EntityNotFoundException("Le Stock dont l'id est " + id + "est introuvable dans la base de données", ErrorCodes.FOURNISSEUR_NOT_FOUND));
    }

    @Override
    public List<StockageDto> stockageProduit(Long idProd) {
        return stockageRepository.findAllParProduitId(idProd).stream().map(stockageMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Stockage findByProduits(Produits produits) {
        return stockageRepository.findByProduits(produits).orElseThrow(() -> new EntityNotFoundException("ce produit est introuvable dans la base de données", ErrorCodes.PRODUCT_NOT_FOUND));
    }

    @Override
    public Stockage fineProduitOrCreatStock(Produits produits) {
        Stockage stockage = new Stockage();
        stockage.setProduits(produits);
        stockage.setQuantite(0);
        return stockageRepository.findByProduits(produits).orElseGet(() -> stockageRepository.save(stockage));
    }

    public StockageDto entreeStock (StockageDto stockageDto ,TypeStock typeStock){
        List<String> errorStock = stockageValidator.validation(stockageDto);
        if(!errorStock.isEmpty()) {
            log.error("Ce stock est invalide {}", stockageDto);
            throw new InvalidEntity("Ce stock n'est pas valide", ErrorCodes.INVALID_STOCK, errorStock);
        }
        stockageDto.setQuantite(Math.abs(stockageDto.getQuantite()));
        stockageDto.setTypeStock(typeStock);

        return stockageMapper.toDto(stockageRepository.save(stockageMapper.toEntity(stockageDto)));
    }

    public StockageDto sortieStock(StockageDto stockageDto, TypeStock typeStock) {
        List<String> errorStock = stockageValidator.validation(stockageDto);
        if(!errorStock.isEmpty()) {
            log.error("Ce stock est invalide {}", stockageDto);
            throw new InvalidEntity("Ce stock n'est pas valide", ErrorCodes.INVALID_STOCK, errorStock);
        }
        stockageDto.setQuantite(
                Math.abs(stockageDto.getQuantite()) * -1
        );

        stockageDto.setTypeStock(typeStock);
        return stockageMapper.toDto(stockageRepository.save(stockageMapper.toEntity(stockageDto)));
    }


}

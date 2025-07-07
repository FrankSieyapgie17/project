package com.licence.project.service;

import com.licence.project.Criteria.StockCriteria;
import com.licence.project.dto.StockageDto;
import com.licence.project.models.Produits;
import com.licence.project.models.Stockage;

import java.math.BigInteger;
import java.util.List;

public interface StockageService {

    List<StockageDto> stockageList();
    StockageDto getByQuantite(Integer quantite);
    StockageDto addStock(StockageDto stockageDto);
    StockageDto removStock(StockageDto stockageDto);
    StockageDto addCorrection(StockageDto stockageDto);
    StockageDto movCorrection(StockageDto stockageDto);
    BigInteger stockProduit(Long idProd);
    StockageDto obtenirId(Long id);
    List<StockageDto> stockageProduit(Long idProd);
    Stockage findByProduits(Produits produits);
    Stockage fineProduitOrCreatStock(Produits produits);
    List<StockageDto> findByCriteria(StockCriteria stockCriteria);

}

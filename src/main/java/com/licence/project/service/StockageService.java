package com.licence.project.service;

import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.StockageDto;
import com.licence.project.models.Produits;
import com.licence.project.models.Stockage;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.List;
import java.util.Optional;

@Service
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

}

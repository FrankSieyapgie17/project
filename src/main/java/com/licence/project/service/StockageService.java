package com.licence.project.service;

import com.licence.project.dto.StockageDto;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.List;

@Service
public interface StockageService {

    public List<StockageDto> stockageList();
    public StockageDto getByQuantite(Integer quantite);
    public StockageDto addStock(StockageDto stockageDto);
    public StockageDto removStock(StockageDto stockageDto);
    public StockageDto addCorrection(StockageDto stockageDto);
    public StockageDto movCorrection(StockageDto stockageDto);
    public BigInteger stockProduit(Long idProd);
    public StockageDto obtenirId(Long id);

}

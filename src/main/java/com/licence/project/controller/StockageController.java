package com.licence.project.controller;


import com.licence.project.Criteria.StockCriteria;
import com.licence.project.controller.Api.StockageApi;
import com.licence.project.dto.StockageDto;
import com.licence.project.service.StockageService;
import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class StockageController implements StockageApi {
    private final StockageService stockageService;
    @Override
    public List<StockageDto> stockageList() {
        return stockageService.stockageList();
    }

    @Override
    public StockageDto getByQuantiteStock(Integer quantite) {
        return stockageService.getByQuantite(quantite);
    }

    @Override
    public StockageDto obtenirIdStock(Long id) {
        return stockageService.obtenirId(id);
    }

    @Override
    public StockageDto addStock(StockageDto stockageDto) {
        return stockageService.addStock(stockageDto);
    }

    @Override
    public StockageDto removeStock(StockageDto stockageDto) {
        return stockageService.removStock(stockageDto);
    }

    @Override
    public StockageDto addCorrection(StockageDto stockageDto) {
        return stockageService.addCorrection(stockageDto);
    }

    @Override
    public StockageDto movCorrection(StockageDto stockageDto) {
        return stockageService.movCorrection(stockageDto);
    }

    @Override
    public BigInteger stockProduit(Long idProd) {
        return stockageService.stockProduit(idProd);
    }

    @Override
    public List<StockageDto> findAllByCriteria(StockCriteria criteria) {
        return stockageService.findByCriteria(criteria);
    }
}

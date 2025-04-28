package com.licence.project.service;

import com.licence.project.dto.StockageDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StockageService {

    public List<StockageDto> stockageList();
    public void deleteStockage(Long id);
    public StockageDto getByQuantite(Integer quantite);
    public String creer(StockageDto stockageDto);
    public String modidifierStk(StockageDto stockageDto);

    public StockageDto obtenirId(Long id);

}

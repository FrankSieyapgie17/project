package com.licence.project.controller;


import com.licence.project.controller.Api.StockageApi;
import com.licence.project.dto.StockageDto;
import com.licence.project.service.StockageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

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
    public StockageDto getByQuantite(Integer quantite) {
        return stockageService.getByQuantite(quantite);
    }

    @Override
    public String creer(StockageDto stockageDto) {
        return null;
    }

    @Override
    public String modidifierStk(StockageDto stockageDto) {
        return null;
    }

    @Override
    public StockageDto obtenirId(Long id) {
        return stockageService.obtenirId(id);
    }
}

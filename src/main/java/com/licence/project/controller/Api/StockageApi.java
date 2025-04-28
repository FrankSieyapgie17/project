package com.licence.project.controller.Api;

import com.licence.project.dto.StockageDto;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(path = "stockage")
public interface StockageApi {

    @GetMapping(path = "liste", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<StockageDto> stockageList();
    @DeleteMapping(path = "delete/{id}")
    public void deleteStockage(@PathVariable Long id);

    @GetMapping(path = "getQuan", produces = MediaType.APPLICATION_JSON_VALUE)
    public StockageDto getByQuantite(Integer quantite);
    @PostMapping(path = "create", consumes = MediaType.APPLICATION_JSON_VALUE)
    public String creer(@RequestBody StockageDto stockageDto);
    @PutMapping(path = "update")
    public String modidifierStk(@RequestBody StockageDto stockageDto);

    @GetMapping(path = "getId/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
    public StockageDto obtenirId(@PathVariable Long id);
}

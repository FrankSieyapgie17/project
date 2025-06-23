package com.licence.project.controller.Api;

import com.licence.project.dto.StockageDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/stockage")
@RequestMapping(path = "stockages")
public interface StockageApi {

    @GetMapping(path = "listeStockage", produces = MediaType.APPLICATION_JSON_VALUE)
    List<StockageDto> stockageList();

    @GetMapping(path = "getQuanStockage", produces = MediaType.APPLICATION_JSON_VALUE)
    StockageDto getByQuantiteStock(Integer quantite);


    @GetMapping(path = "getIdStockage/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
    StockageDto obtenirIdStock(@PathVariable Long id);

    @PostMapping(path = "addStock", consumes = MediaType.APPLICATION_JSON_VALUE)
    StockageDto addStock(@RequestBody StockageDto stockageDto);

    @PostMapping(path = "removeStock", consumes = MediaType.APPLICATION_JSON_VALUE)
    StockageDto removeStock(@RequestBody StockageDto stockageDto);

    @PostMapping(path = "addCorrection", consumes = MediaType.APPLICATION_JSON_VALUE)
    StockageDto addCorrection(@RequestBody StockageDto stockageDto);

    @PostMapping(path = "movCorrection", consumes = MediaType.APPLICATION_JSON_VALUE)
    StockageDto movCorrection(@RequestBody StockageDto stockageDto);

    @GetMapping(path = "stockproduit/{idProd}", produces = MediaType.APPLICATION_JSON_VALUE)
    BigInteger stockProduit(@PathVariable Long idProd);
}

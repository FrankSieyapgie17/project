package com.licence.project.controller.Api;

import com.licence.project.Criteria.StockCriteria;
import com.licence.project.dto.StockageDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/stockage")
public interface StockageApi {

    @GetMapping(path = APP_ROOT + "/stockages/listeStockage", produces = MediaType.APPLICATION_JSON_VALUE)
    List<StockageDto> stockageList();

    @GetMapping(path = APP_ROOT + "/stockages/getQuanStockage", produces = MediaType.APPLICATION_JSON_VALUE)
    StockageDto getByQuantiteStock(Integer quantite);


    @GetMapping(path = APP_ROOT + "/stockages/getIdStockage/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
    StockageDto obtenirIdStock(@PathVariable Long id);

    @PostMapping(path = APP_ROOT + "/stockages/addStock", consumes = MediaType.APPLICATION_JSON_VALUE)
    StockageDto addStock(@RequestBody StockageDto stockageDto);

    @PostMapping(path = APP_ROOT + "/stockages/removeStock", consumes = MediaType.APPLICATION_JSON_VALUE)
    StockageDto removeStock(@RequestBody StockageDto stockageDto);

    @PostMapping(path = APP_ROOT + "/stockages/addCorrection", consumes = MediaType.APPLICATION_JSON_VALUE)
    StockageDto addCorrection(@RequestBody StockageDto stockageDto);

    @PostMapping(path = APP_ROOT + "/stockages/movCorrection", consumes = MediaType.APPLICATION_JSON_VALUE)
    StockageDto movCorrection(@RequestBody StockageDto stockageDto);

    @GetMapping(path = APP_ROOT + "/stockages/stockproduit/{idProd}", produces = MediaType.APPLICATION_JSON_VALUE)
    BigInteger stockProduit(@PathVariable Long idProd);

    @PostMapping(path = APP_ROOT + "/stockages/findAllByCriteria")
    List<StockageDto> findAllByCriteria(@RequestBody StockCriteria criteria);
}

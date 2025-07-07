package com.licence.project.controller.Api;

import com.licence.project.dto.ProduitRecuDto;
import com.licence.project.dto.ReceptionDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;

@Api(APP_ROOT + "/reception")
public interface ReceptionApi {

    @GetMapping(path = APP_ROOT + "/receptions/liste", produces = MediaType.APPLICATION_JSON_VALUE)
    List<ReceptionDto> receptionList();

    @DeleteMapping(path = APP_ROOT + "/receptions/delete/{id}")
    void deleteReception(@PathVariable Long id);

    @PostMapping(path = APP_ROOT + "/receptions/create", consumes = MediaType.APPLICATION_JSON_VALUE)
    ReceptionDto creerReception(@RequestBody ReceptionDto receptionDto);


    @GetMapping(path = APP_ROOT + "/receptions/get/{id}")
    ReceptionDto getByIdReception(@PathVariable Long id);

    @PatchMapping(path = APP_ROOT + "/receptions/addProdToReception/{idRecep}")
    ReceptionDto addProdToReception(@PathVariable Long idRecep,@RequestBody ProduitRecuDto produitRecuDto);

    @PatchMapping(path = APP_ROOT + "/receptions/removeProductToReception/{idRecep}/{prodId}")
    String removeProdToReception(@PathVariable Long idRecep,@PathVariable Long prodId);

    @PatchMapping(path = APP_ROOT + "/receptions/reception/{idRecep}/{ProdId}/{newQte}")
    ReceptionDto updateQtProdToRecep(@PathVariable Long idRecep,@PathVariable Long ProdId,@PathVariable Integer newQte);

}

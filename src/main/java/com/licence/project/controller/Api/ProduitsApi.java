package com.licence.project.controller.Api;

import com.licence.project.Criteria.ProduitCriteria;
import com.licence.project.dto.CmdClientDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.VenteDto;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/produit")
public interface ProduitsApi {

    @PostMapping(path = APP_ROOT + "/produits/createProduit")
    ProduitsDto createProduit(@RequestBody ProduitsDto produitsDto);

    @PutMapping(path = APP_ROOT + "/produits/updateProduit")
    String updateProduit(@RequestBody ProduitsDto produitsDto);

    @GetMapping(path = APP_ROOT + "/produits/listeProduit")
    List<ProduitsDto> findAllProduits();

    @GetMapping(path = APP_ROOT + "/produits/lireProduit/{id}")
    ProduitsDto findProduitById(@PathVariable Long id);

    @GetMapping(path = APP_ROOT + "/produits/getCodeProduit/{code}")
    ProduitsDto findByCode(@PathVariable String code) ;

    @DeleteMapping(path = APP_ROOT + "/produits/deleteProduit/{id}")
    String delete(@PathVariable Long id);

    @GetMapping(path = APP_ROOT + "/produits/listeVenteProduit/{idProd}")
    List<VenteDto> historiqueVente(@PathVariable Long idProd);

    @GetMapping(path = APP_ROOT + "/produits/listeCmdClient/{idProd}")
    List<CmdClientDto> historiqueCmdClient(@PathVariable Long idProd);

    @GetMapping(path = APP_ROOT + "/produits/listeProduitsByCat/{idCat}")
    List<ProduitsDto> findProduitByCategorie(@PathVariable Long idCat);

    @GetMapping(path = APP_ROOT + "/produits/findProduitByMarque")
    List<ProduitsDto> findProduitByMarque(@RequestParam("nomMarque") String nomMarque);

    @PostMapping(path = APP_ROOT + "/produits/findByCriteria")
    List<ProduitsDto> findAllProduitByCriteria(@RequestBody ProduitCriteria criteria);

}

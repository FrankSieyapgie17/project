package com.licence.project.controller.Api;

import com.licence.project.dto.CmdClientDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.VenteDto;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/produit")
@RequestMapping(path = "produits")
public interface ProduitsApi {

    @PostMapping(path = "createProduit")
    ProduitsDto createProduit(@RequestBody ProduitsDto produitsDto);

    @PutMapping(path = "updateProduit")
    String updateProduit(@RequestBody ProduitsDto produitsDto);

    @GetMapping(path = "listeProduit")
    List<ProduitsDto> findAllProduits();

    @GetMapping(path = "lireProduit/{id}")
    ProduitsDto findProduitById(@PathVariable Long id);

    @GetMapping(path = "getCodeProduit/{code}")
    ProduitsDto findByCode(@PathVariable String code) ;

    @DeleteMapping(path = "deleteProduit/{id}")
    String delete(@PathVariable Long id);

    @GetMapping(path = "listeVenteProduit/{idProd}")
    List<VenteDto> historiqueVente(@PathVariable Long idProd);

    @GetMapping(path = "listeCmdClient/{idProd}")
    List<CmdClientDto> historiqueCmdClient(@PathVariable Long idProd);

    @GetMapping(path = "listeProduitsByCat/{idCat}")
    List<ProduitsDto> findProduitByCategorie(@PathVariable Long idCat);

    @GetMapping(path = "/findProduitByMarque")
    List<ProduitsDto> findProduitByMarque(@RequestParam("nomMarque") String nomMarque);

}

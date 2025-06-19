package com.licence.project.controller.Api;

import com.licence.project.dto.CmdClientDto;
import com.licence.project.dto.FournisseurDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.models.Produits;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/produit")
@RequestMapping(path = "produits")
public interface ProduitsApi {

    @PostMapping(path = "create")
    ProduitsDto create(@RequestBody ProduitsDto produitsDto);

    @PutMapping(path = "update")
    String update(@RequestBody ProduitsDto produitsDto);

    @GetMapping(path = "liste")
    List<ProduitsDto> findAll();

    @GetMapping(path = "lire/{id}")
    ProduitsDto findProduitById(@PathVariable Long id);

    @GetMapping(path = "getCode/{code}")
    ProduitsDto findByCode(@PathVariable String code) ;

    @DeleteMapping(path = "delete/{id}")
    String delete(@PathVariable Long id);

    @GetMapping(path = "listeVente/{idProd}")
    List<VenteDto> historiqueVente(@PathVariable Long idProd);

    @GetMapping(path = "listeCmdClient/{idProd}")
    List<CmdClientDto> historiqueCmdClient(@PathVariable Long idProd);

    @GetMapping(path = "listeProduitsByCat/{idCat}")
    List<ProduitsDto> findProduitByCategorie(@PathVariable Long idCat);

}

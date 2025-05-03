package com.licence.project.controller.Api;

import com.licence.project.dto.CmdClientDto;
import com.licence.project.dto.FournisseurDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.models.Produits;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(path = "produit")
public interface ProduitsApi {

    @PostMapping(path = "create")
    ProduitsDto create(@RequestBody ProduitsDto produitsDto);

    @PutMapping(path = "update")
    public String update(@RequestBody ProduitsDto produitsDto);

    @GetMapping(path = "liste")
    public List<ProduitsDto> findAll();

    @GetMapping(path = "lire/{id}")
    public ProduitsDto findProduitById(@PathVariable Long id);

    @GetMapping(path = "code")
    public ProduitsDto findByCode(String code) ;

    @DeleteMapping(path = "delete/{id}")
    public void delete(@PathVariable Long id);

    @GetMapping(path = "listeVente/{idProd}")
    List<VenteDto> historiqueVente(@PathVariable Long idProd);

    @GetMapping(path = "listeCmdClient/{idProd}")
    List<CmdClientDto> historiqueCmdClient(@PathVariable Long idProd);

    @GetMapping(path = "listeProduitsByCat/{idCat}")
    List<ProduitsDto> findProduitByCategorie(@PathVariable Long idCat);

}

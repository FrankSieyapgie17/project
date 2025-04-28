package com.licence.project.controller;

import com.licence.project.controller.Api.ProduitsApi;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.models.Produits;
import com.licence.project.service.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequiredArgsConstructor
public class ProduitsController implements ProduitsApi {

    private final ProduitService produitsService;

    @Override
    public ProduitsDto create(ProduitsDto produitsDto){
        return this.produitsService.Creer(produitsDto);
    }
    @Override
    public String update(ProduitsDto produitsDto){
        return this.produitsService.modifierProduit(produitsDto);
    }
    @Override
    public List<ProduitsDto> findAll(){
        return this.produitsService.PoductList();
    }
    @Override
    public ProduitsDto findProduitById(Long id){
        return this.produitsService.abtenirId(id);
    }
    @Override

    public ProduitsDto findByCode(String code){
        return this.produitsService.findProductByCode(code);
    }
    @Override
    public void delete(Long id){
        this.produitsService.supprimerProduct(id);

    }


}

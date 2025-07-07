package com.licence.project.controller;

import com.licence.project.Criteria.ProduitCriteria;
import com.licence.project.controller.Api.ProduitsApi;
import com.licence.project.dto.CmdClientDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.service.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProduitsController implements ProduitsApi {

    private final ProduitService produitsService;

    @Override
    public ProduitsDto createProduit(ProduitsDto produitsDto){
        return this.produitsService.Creer(produitsDto);
    }
    @Override
    public String updateProduit(ProduitsDto produitsDto){
        return this.produitsService.modifierProduit(produitsDto);
    }
    @Override
    public List<ProduitsDto> findAllProduits(){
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
    public String delete(Long id) {
       return this.produitsService.supprimerProduct(id);
    }

    @Override
    public List<VenteDto> historiqueVente(Long idProd) {
        return produitsService.historiqueVente(idProd);
    }

    @Override
    public List<CmdClientDto> historiqueCmdClient(Long idProd) {
        return produitsService.historiqueCmdClient(idProd);
    }

    @Override
    public List<ProduitsDto> findProduitByCategorie(Long idCat) {
        return produitsService.findProduitByCategorie(idCat);
    }

    @Override
    public List<ProduitsDto> findProduitByMarque(String nomMarque) {
        return produitsService.findProduitByMarque(nomMarque);
    }

    @Override
    public List<ProduitsDto> findAllProduitByCriteria(ProduitCriteria criteria) {
        return produitsService.findByCriteria(criteria);
    }
}

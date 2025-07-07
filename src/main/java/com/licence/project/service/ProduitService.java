package com.licence.project.service;

import com.licence.project.Criteria.ProduitCriteria;
import com.licence.project.dto.CmdClientDto;
import com.licence.project.dto.MarqueDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.models.Produits;

import java.util.List;

public interface ProduitService {

    List<ProduitsDto> PoductList();
    ProduitsDto findProductByCode(String code);
    String supprimerProduct(Long id);
    String modifierProduit(ProduitsDto produitsDto);
    ProduitsDto Creer(ProduitsDto produitsDto);
    ProduitsDto abtenirId(Long id);
    List<VenteDto> historiqueVente(Long idLigVente);
    List<CmdClientDto> historiqueCmdClient(Long idProd);
    List<ProduitsDto> findProduitByCategorie(Long idCat);
    List<ProduitsDto> findProduitByMarque(String nomMarque);
    List<ProduitsDto> findByCriteria(ProduitCriteria criteria);
}

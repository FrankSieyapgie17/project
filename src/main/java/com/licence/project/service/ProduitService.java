package com.licence.project.service;

import com.licence.project.dto.*;
import com.licence.project.models.Produits;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProduitService {

    public List<ProduitsDto> PoductList();
    public ProduitsDto findProductByCode(String code);
    public void supprimerProduct(Long id);
    public String modifierProduit(ProduitsDto produitsDto);
    public ProduitsDto Creer(ProduitsDto produitsDto);
    public ProduitsDto abtenirId(Long id);
    List<VenteDto> historiqueVente(Long idProd);
    List<CmdClientDto> historiqueCmdClient(Long idProd);
    List<ProduitsDto> findProduitByCategorie(Long idCat);
}

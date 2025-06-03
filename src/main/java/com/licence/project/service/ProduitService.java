package com.licence.project.service;

import com.licence.project.dto.CmdClientDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.VenteDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProduitService {

    List<ProduitsDto> PoductList();
    ProduitsDto findProductByCode(String code);
    void supprimerProduct(Long id);
    String modifierProduit(ProduitsDto produitsDto);
    ProduitsDto Creer(ProduitsDto produitsDto);
    ProduitsDto abtenirId(Long id);
    List<VenteDto> historiqueVente(Long idLigVente);
    List<CmdClientDto> historiqueCmdClient(Long idProd);
    List<ProduitsDto> findProduitByCategorie(Long idCat);
}

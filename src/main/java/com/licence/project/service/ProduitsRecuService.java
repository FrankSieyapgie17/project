package com.licence.project.service;

import com.licence.project.dto.ProduitRecuDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProduitsRecuService {


    public List<ProduitRecuDto> PoductRecuList();
    public void supprimerProductRecu(Long id);
    public String modifierProduitRecu(ProduitRecuDto produitRecuDto);
    public ProduitRecuDto Creer(ProduitRecuDto produitRecuDto);
    public ProduitRecuDto abtenirId(Long id);

    public void receptionProduits(Long prodId, int add);
    public void venteProduits(Long prodId, int mov);
}

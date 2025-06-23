package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.Utils.ServiceUtils;
import com.licence.project.dto.CmdClientDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.mapper.CmdClientMapper;
import com.licence.project.mapper.ProduitsMapper;
import com.licence.project.mapper.UtilisateurMapper;
import com.licence.project.mapper.VenteMapper;
import com.licence.project.models.Categorie;
import com.licence.project.models.Marque;
import com.licence.project.models.Produits;
import com.licence.project.models.Stockage;
import com.licence.project.models.enumeration.SourceStock;
import com.licence.project.models.enumeration.TypeStock;
import com.licence.project.repository.*;
import com.licence.project.service.LogService;
import com.licence.project.service.ProduitService;
import com.licence.project.validator.ProduitsValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@Service
public class ProduitServiceImpl implements ProduitService {

    private final ProduitsMapper produitsMapper;
    private final ProduitsRepository produitsRepository;
    private final VenteRepository venteRepository;
    private final CmdClientRepositry cmdClientRepositry;
    private final CategorieRepository categorieRepository;
    private final StockageRepository stockageRepository;
    private final VenteMapper venteMapper;
    private final CmdClientMapper cmdClientMapper;
    private final MarqueRepository marqueRepository;
    private final UtilisateurMapper utilisateurMapper;
    private final ServiceUtils serviceUtils;
    private final LogService logService;

    @Override
    public List<ProduitsDto> PoductList() {
        return this.produitsRepository.findAll().stream()
                .map(produitsMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProduitsDto findProductByCode(String code) {
        if(!StringUtils.hasLength(code)) {
            throw new InvalidOperationException("Ce code est introuvable");
        }
        return produitsRepository.findProduitsByCode(code).map(produitsMapper::toDto).orElseThrow(()->
                new EntityNotFoundException("Le produit dont le code est" + code + "est introuvable",
                        ErrorCodes.PRODUCT_NOT_FOUND));
    }

    @Override
    public String supprimerProduct(Long id) {
        if(id == null){
            throw new InvalidOperationException("Le produit dont l'identifiant est" + id + "est introuvable");
        }
        this.produitsRepository.deleteById(id);
       // logService.logAction("Produits supprimés","Supression","Table Produit", utilisateurMapper.toDto(serviceUtils.currentUser()));
        return "Produit supprimé avec succès";
    }

    @Override
    public String modifierProduit(ProduitsDto produitsDto) {
        if(produitsDto.getId() != null){
        produitsMapper.toDto(produitsRepository.save(produitsMapper.toEntity(produitsDto)));
        }
        return "Mise à jour effectuée avec succès";
    }

    @Override
    public ProduitsDto Creer(ProduitsDto produitsDto) {
        List<String> errors = ProduitsValidator.validation(produitsDto);
        if(!errors.isEmpty()){
            log.error("le produit est invalide {}", produitsDto);
            throw new InvalidEntity("ce produit n'est pas valide", ErrorCodes.INVALID_PRODUCT, errors);
        }

        // Vérification de la catégorie
        Categorie categorie = categorieRepository.findById(produitsDto.getCategorieDto().getId())
                .orElseThrow(() -> new EntityNotFoundException("Catégorie introuvable", ErrorCodes.CATEGORIE_NOT_FOUND));

        // Verification de la marque
        Marque marque = marqueRepository.findById(produitsDto.getMarque().getId())
                .orElseThrow(() -> new EntityNotFoundException("Marque introuvable", ErrorCodes.MARQUE_NOT_FOUND));

        Produits produit = produitsMapper.toEntity(produitsDto);
        produit.setCategorie(categorie); // Cette ligne est cruciale
        produit.setMarque(marque);

        Produits produitEnregistre = produitsRepository.save(produit);

        Stockage stockageInitial = new Stockage();
        stockageInitial.setProduits(produitEnregistre);
        stockageInitial.setQuantite(produit.getQuantite());
        stockageInitial.setTypeStock(TypeStock.CREATION); // ou TypeStock.CORRECT_PLUS selon ta logique
        stockageInitial.setSourceStock(SourceStock.CREATION); // si applicable
        stockageRepository.save(stockageInitial);

        return produitsMapper.toDto(produitEnregistre);
    }

    @Override
    public ProduitsDto abtenirId(Long id) {
        if(id == null){
            throw new InvalidOperationException("L'id d'un produit ne peut être null");
        }
        return produitsRepository.findById(id).map(produitsMapper::toDto).orElseThrow(()->
                new EntityNotFoundException("Le produit dont l'ID est" + id + "est introuvable",
                        ErrorCodes.PRODUCT_NOT_FOUND));
    }

    // Méthode permettant de recuperer l'historique des ventes
    @Override
    public List<VenteDto> historiqueVente(Long idProd) {
        return venteRepository.findAllByLigneVentes(idProd)
                .stream().map(venteMapper::toDto)
                .collect(Collectors.toList());
    }

    //Méthode permettant de recuperer une historique des commandes client ( commande passées par les clients)
    @Override
    public List<CmdClientDto> historiqueCmdClient(Long idProd) {
        return cmdClientRepositry.findAllByProduitsId(idProd)
                .stream().map(cmdClientMapper::toDto)
                .collect(Collectors.toList());
    }

    //Méthode permettant de recuperer les produits par catégorie
    @Override
    public List<ProduitsDto> findProduitByCategorie(Long idCat) {
        return produitsRepository.findAllParCategorie(idCat)
                .stream().map(produitsMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProduitsDto> findProduitByMarque(String nomMarque) {
        Optional<Marque> marque = marqueRepository.findByNomMarque(nomMarque);
        if (!marque.isPresent()) {
            log.error("Le marque est introuvable");
            throw new EntityNotFoundException("", ErrorCodes.MARQUE_NOT_FOUND);
        }
        return produitsRepository.findAllByNomMarque(nomMarque)
                .stream().map(produitsMapper::toDto)
                .collect(Collectors.toList());
    }

    private String AleatoireCode(Produits produits){
        Random random = new Random();
        int randomInteger = random.nextInt(999999);
        String coder = String.format("%06d", randomInteger);
        produits.setCode(coder);
        return coder;
    }
}

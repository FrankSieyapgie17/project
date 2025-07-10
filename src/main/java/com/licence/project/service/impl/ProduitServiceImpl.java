package com.licence.project.service.impl;

import com.licence.project.Criteria.ProduitCriteria;
import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.Utils.MethodeUtils;
import com.licence.project.configuration.ApplicationProperties;
import com.licence.project.dto.CmdClientDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.mapper.CmdClientMapper;
import com.licence.project.mapper.ProduitsMapper;
import com.licence.project.mapper.VenteMapper;
import com.licence.project.models.*;
import com.licence.project.models.enumeration.SourceStock;
import com.licence.project.models.enumeration.TypeStock;
import com.licence.project.repository.*;
import com.licence.project.service.LogService;
import com.licence.project.service.ProduitService;
import com.licence.project.service.UtilisateurService;
import com.licence.project.specification.ProduitSpecifique;
import com.licence.project.validator.ProduitsValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import static com.licence.project.Utils.MethodeUtils.getPrefixDocumentByDate;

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
    private final UtilisateurService utilisateurService;
    private final LogService logService;
    private final LogRepository logRepository;
    private final ApplicationProperties applicationProperties;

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
        Log logguer = logService.logAction("Produits supprimés","Supression","Table Produit", utilisateurService.getCurrentUser());
        logRepository.save(logguer);
        return "Produit supprimé avec succès";
    }

    @Override
    public String modifierProduit(ProduitsDto produitsDto) {
        if(produitsDto.getId() != null){
            addImage(produitsDto);
        produitsMapper.toDto(produitsRepository.save(produitsMapper.toEntity(produitsDto)));
        }
        Log loggeur = logService.logAction("Modification Produit","Modification","Table Produit", utilisateurService.getCurrentUser());
        logRepository.save(loggeur);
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
        Categorie categorie = categorieRepository.findById(produitsDto.getCategorieId())
                .orElseThrow(() -> new EntityNotFoundException("Catégorie introuvable", ErrorCodes.CATEGORIE_NOT_FOUND));

        // Verification de la marque
        Marque marque = marqueRepository.findById(produitsDto.getMarqueId())
                .orElseThrow(() -> new EntityNotFoundException("Marque introuvable", ErrorCodes.MARQUE_NOT_FOUND));

        addImage(produitsDto);
        Produits produit = produitsMapper.toEntity(produitsDto);
        produit.setCategorie(categorie); // Cette ligne est cruciale
        produit.setMarque(marque);

        Produits produitEnregistre = produitsRepository.save(produit);

        Stockage stockageInitial = new Stockage();
        stockageInitial.setProduits(produitEnregistre);
        stockageInitial.setQuantite(produit.getQuantite());
        stockageInitial.setTypeStock(TypeStock.CREATION);
        stockageInitial.setSourceStock(SourceStock.CREATION);
        stockageRepository.save(stockageInitial);
        Log loggeur = logService.logAction("Enregistrement Produit","Création","Table Produit", utilisateurService.getCurrentUser());
        logRepository.save(loggeur);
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

    @Override
    public List<ProduitsDto> findByCriteria(ProduitCriteria criteria) {
        Pageable p = MethodeUtils.findAllByCriteria(criteria.getClassement(), criteria.getTypeClassement(), criteria.getLimite(), criteria);
        return produitsMapper.toDto(
                produitsRepository.findAll(ProduitSpecifique.getSpecification(criteria), p).getContent());

    }

    public void addImage( ProduitsDto produitsDto) {
        String prefixe = getPrefixDocumentByDate();
        String fileStore = applicationProperties.getUpload().getResourcesServerStore() + prefixe + "_" + produitsDto.getExtension();
        String fileUrl = applicationProperties.getUpload().getResourcesServerStoreUrl() + prefixe + "_" + produitsDto.getExtension();
        if (produitsDto.getByteImage()!= null) {
            try (FileOutputStream fileOutputStream = new FileOutputStream(fileStore)) {

                // a ce niveau on  reconstruire l'image puis on enregistre

                fileOutputStream.write(produitsDto.getByteImage());
                produitsDto.setImage(fileUrl);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    private String AleatoireCode(Produits produits){
        Random random = new Random();
        int randomInteger = random.nextInt(999999);
        String coder = String.format("%06d", randomInteger);
        produits.setCode(coder);
        return coder;
    }
}

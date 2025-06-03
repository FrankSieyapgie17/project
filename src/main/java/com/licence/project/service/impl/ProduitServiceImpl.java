package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.dto.CategorieDto;
import com.licence.project.dto.CmdClientDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.mapper.CmdClientMapper;
import com.licence.project.mapper.FournisseurMapper;
import com.licence.project.mapper.ProduitsMapper;
import com.licence.project.mapper.VenteMapper;
import com.licence.project.models.Produits;
import com.licence.project.repository.*;
import com.licence.project.service.CategorieService;
import com.licence.project.service.ProduitService;
import com.licence.project.validator.ProduitsValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;


@Slf4j
@RequiredArgsConstructor
public class ProduitServiceImpl implements ProduitService {

    private final ProduitsMapper produitsMapper;
    private final ProduitsValidator produitsValidator;
    private final ProduitsRepository produitsRepository;
    private final VenteRepository venteRepository;
    private final CmdClientRepositry cmdClientRepositry;
    private final CategorieRepository categorieRepository;
    private final FournisseurRepository fournisseurRepository;
    private final VenteMapper venteMapper;
    private CategorieService categorieService;
    private final FournisseurMapper fournisseurMapper;
    private final CmdClientMapper cmdClientMapper;

    @Override
    public List<ProduitsDto> PoductList() {
        return this.produitsRepository.findAll().stream()
                .map(produitsMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProduitsDto findProductByCode(String code) {
        if(!StringUtils.hasLength(code)){
            log.error("Ce code est introuvable");
            return null;
        }
        Optional<Produits> produitsOp = this.produitsRepository.findProduitsByCode(code);
        ProduitsDto dto = produitsMapper.toDto(produitsOp.get());
        return Optional.of(dto).orElseThrow(()->
                new EntityNotFoundException("Le produit dont le code est" + code + "est introuvable",
                        ErrorCodes.PRODUCT_NOT_FOUND)
        );
    }

    @Override
    public void supprimerProduct(Long id) {
        if(id == null){
            log.error("Le produit dont l'identifiant est" + id + "est introuvable");
            return ;
        }
        this.produitsRepository.deleteById(id);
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
        List<String> errors = produitsValidator.validation(produitsDto);
        if(!errors.isEmpty()){
            log.error("le produit est invalide {}", produitsDto);
            throw new InvalidEntity("ce produit n'est pas valide", ErrorCodes.INVALID_PRODUCT, errors);
        }

        CategorieDto dto = categorieService.obtenirById(produitsDto.getCategorieDto().getId());
        if(dto != null) {
            this.produitsMapper.toDto(produitsRepository.save(produitsMapper.toEntity(produitsDto)));
        }
        return produitsDto;
    }

    @Override
    public ProduitsDto abtenirId(Long id) {
        if(id == null){
            log.error("Produit introvable");
            return null;
        }
        Optional<Produits> obProduits = this.produitsRepository.findById(id);

        ProduitsDto dtoProd = produitsMapper.toDto(obProduits.get());

        return Optional.of(dtoProd).orElseThrow(()->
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

    private String AleatoireCode(Produits produits){
        Random random = new Random();
        int randomInteger = random.nextInt(999999);
        String coder = String.format("%06d", randomInteger);
        produits.setCode(coder);
        return coder;
    }
}

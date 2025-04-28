package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.mapper.ProduitsMapper;
import com.licence.project.models.Produits;
import com.licence.project.repository.ProduitsRepository;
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


@Service
@Slf4j
@RequiredArgsConstructor
public class ProduitServiceImpl implements ProduitService {

    private final ProduitsMapper produitsMapper;
    private ProduitsValidator produitsValidator;
    private final ProduitsRepository produitsRepository;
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
        return produitsMapper.toDto(produitsRepository.save(produitsMapper.toEntity(produitsDto)));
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

    public String AleatoireCode(Produits produits){
        Random random = new Random();
        int randomInteger = random.nextInt(999999);
        String coder = String.format("%06d", randomInteger);
        produits.setCode(coder);
        return coder;
    }
}

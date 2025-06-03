package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.dto.ProduitRecuDto;
import com.licence.project.mapper.ProduitRecuMapper;
import com.licence.project.models.ProduitsRecu;
import com.licence.project.repository.ProduitsRecuRepository;
import com.licence.project.service.ProduitsRecuService;
import com.licence.project.service.StockageService;
import com.licence.project.validator.ProduitRecuValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Slf4j
@Service
@RequiredArgsConstructor
public class ProduitsRecuServiceImpl implements ProduitsRecuService {
        private final ProduitsRecuRepository produitsRecuRepository;
        private final ProduitRecuMapper produitRecuMapper;
        private final ProduitRecuValidator produitRecuValidator;
        private StockageService stockageService;


    public void receptionProduits(Long prodId, int add) {
       Optional<ProduitsRecu> opProduitRecu = produitsRecuRepository.findById(prodId);
       ProduitRecuDto opProduitRecuDto= produitRecuMapper.toDto(opProduitRecu.get());

        Optional.of(opProduitRecuDto).orElseThrow(()-> new EntityNotFoundException(""));

        opProduitRecuDto.setQuantite(opProduitRecuDto.getQuantite() + add);
        produitRecuMapper.toDto(produitsRecuRepository.save(produitRecuMapper.toEntity(opProduitRecuDto)));

    }


    public void venteProduits(Long prodId, int mov) {

        Optional<ProduitsRecu> opProduitRecu = produitsRecuRepository.findById(prodId);
        ProduitRecuDto opProduitRecuDto= produitRecuMapper.toDto(opProduitRecu.get());

        Optional.of(opProduitRecuDto).orElseThrow(()-> new EntityNotFoundException(""));

        opProduitRecuDto.setQuantite(opProduitRecuDto.getQuantite() - mov);
        produitRecuMapper.toDto(produitsRecuRepository.save(produitRecuMapper.toEntity(opProduitRecuDto)));
    }
}

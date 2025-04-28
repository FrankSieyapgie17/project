package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.StockageDto;
import com.licence.project.mapper.ProduitsMapper;
import com.licence.project.mapper.StockageMapper;
import com.licence.project.models.Produits;
import com.licence.project.models.Stockage;
import com.licence.project.repository.ProduitsRepository;
import com.licence.project.repository.StockageRepository;
import com.licence.project.service.StockageService;
import com.licence.project.validator.StockageValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Slf4j
@RequiredArgsConstructor
@Service
public class StockageServiceImpl implements StockageService {
    private final StockageRepository stockageRepository;
    private final StockageValidator stockageValidator;
    private final StockageMapper stockageMapper;

    @Override
    public List<StockageDto> stockageList() {
        return stockageRepository.findAll()
                .stream().map(stockageMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteStockage(Long id) {
        if(id == null){
            log.error("");
            return ;
        }
        stockageRepository.deleteById(id);
    }

    @Override
    public StockageDto getByQuantite(Integer quantite) {
        if(quantite == null){
            log.error("Stock introuvble");
            return null;
        }
        Optional<Stockage> opStock = stockageRepository.findByQuantite(quantite);
        StockageDto opStockDto = stockageMapper.toDto(opStock.get());
        return Optional.of(opStockDto).
                orElseThrow(()->
                        new EntityNotFoundException("le Stock ayant pour quantité " + quantite + " est introuvable", ErrorCodes.FOURNISSEUR_NOT_FOUND));
    }

    @Override
    public String creer(StockageDto stockageDto) {
        List<String> errorsStk = stockageValidator.validation(stockageDto);
        if(!errorsStk.isEmpty()){
            log.error("Invalid Stockage {}", stockageDto);
            throw new InvalidEntity("Ce stockage est invalide", ErrorCodes.INVALID_CATEGORIE,errorsStk);
        }
        stockageMapper.toDto(stockageRepository.save(stockageMapper.toEntity(stockageDto)));
        return "Stockage effectué avec succès";
    }

    @Override
    public String modidifierStk(StockageDto stockageDto) {
        if (stockageDto.getId() != null){
            stockageMapper.toDto(stockageRepository.save(stockageMapper.toEntity(stockageDto)));
        }
        return "Mise à jour effectuée avec succès";
    }

    @Override
    public StockageDto obtenirId(Long id) {
        if(id == null){
            log.error("Stock Introuvable");
            return null;
        }
        Optional<Stockage> optional = stockageRepository.findById(id);
        StockageDto stockageDto = stockageMapper.toDto(optional.get());
        return Optional.of(stockageDto).orElseThrow(()->
                new EntityNotFoundException("Le Stock dont l'id est " + id + "est introuvable dans la base de données", ErrorCodes.FOURNISSEUR_NOT_FOUND));
    }

}

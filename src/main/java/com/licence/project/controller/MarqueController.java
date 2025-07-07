package com.licence.project.controller;


import com.licence.project.Criteria.MarqueCriteria;
import com.licence.project.controller.Api.MarqueApi;
import com.licence.project.dto.MarqueDto;
import com.licence.project.service.MarqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MarqueController implements MarqueApi {
    private final MarqueService marqueService;

    @Override
    public MarqueDto findByNomMarque(String nom) {
        return marqueService.findByNom(nom);
    }

    @Override
    public MarqueDto findByIdMarque(Long id) {
        return marqueService.findById(id);
    }

    @Override
    public List<MarqueDto> findAllMarque() {
        return marqueService.findAll();
    }

    @Override
    public String deleteMarque(Long id) {
        return marqueService.delete(id);
    }

    @Override
    public String updateMarque(MarqueDto marqueDto) {
        return marqueService.update(marqueDto);
    }

    @Override
    public String addMarque(MarqueDto marqueDto) {
        return marqueService.add(marqueDto);
    }

    @Override
    public List<MarqueDto> findAllByCriteria(MarqueCriteria marqueCriteria) {
        return marqueService.findByCriteria(marqueCriteria);
    }
}

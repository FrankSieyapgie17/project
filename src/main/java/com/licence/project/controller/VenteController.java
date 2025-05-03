package com.licence.project.controller;

import com.licence.project.controller.Api.VenteApi;
import com.licence.project.dto.VenteDto;
import com.licence.project.models.StatutVente;
import com.licence.project.models.Vente;
import com.licence.project.service.VenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class VenteController implements VenteApi {

    private final VenteService venteService;

    @Override
    public List<VenteDto> venteList() {
        return venteService.venteList();
    }

    @Override
    public VenteDto findByDate(LocalDateTime date) {
        return venteService.findByDate(date);
    }

    @Override
    public VenteDto findByStatut(StatutVente statutVente) {
        return venteService.findByStatut(statutVente);
    }

    @Override
    public String creerVente(VenteDto venteDto) {
        return venteService.creerVente(venteDto);
    }

    @Override
    public String updateVente(VenteDto venteDto) {
        return venteService.updateVente(venteDto);
    }

    @Override
    public void delete(Long id) {
        venteService.delete(id);
    }

    @Override
    public VenteDto obtenirId(Long id) {
        return venteService.obtenirId(id);
    }
}

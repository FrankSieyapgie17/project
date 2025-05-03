package com.licence.project.service;

import com.licence.project.dto.VenteDto;
import com.licence.project.models.StatutVente;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Service
public interface VenteService {

    List<VenteDto> venteList();
    VenteDto findByDate(LocalDateTime date);
    VenteDto findByStatut(StatutVente statutVente);
    String creerVente(VenteDto venteDto);
    String updateVente(VenteDto venteDto);
    void delete(Long  id);

    void venteProduit(Long id, int quantite);
    VenteDto obtenirId(Long id);
}

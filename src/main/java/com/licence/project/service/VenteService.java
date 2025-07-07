package com.licence.project.service;

import com.licence.project.Criteria.VenteCriteria;
import com.licence.project.dto.LigneVenteDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.models.enumeration.StatutVente;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

public interface VenteService {

    List<VenteDto> venteList();
    VenteDto findByDate(LocalDateTime date);
    List<VenteDto> findAllByStatut(StatutVente statutVente);
    String creerVente(VenteDto venteDto);
    VenteDto updateQteVente(Long idVente, Long idLigVente, Integer quantite);
    VenteDto modifierClient(Long idCmd, Long idClient);
    VenteDto modifierProduit(Long  idVente, Long idLigVente, Long idProd);
    VenteDto deleteProduit(Long idVente, Long idLigVente);
    void delete(Long  id);
    VenteDto updateStatusVente(Long idVente, StatutVente statutVente);
    List<LigneVenteDto> findAllLigneVenteByVente(Long idVente);

    List<VenteDto> findVenteByCriteria(VenteCriteria criteria);
    VenteDto updateVente(VenteDto venteDto);
    void venteProduit(Long id, int quantite);
    VenteDto obtenirId(Long id);
}

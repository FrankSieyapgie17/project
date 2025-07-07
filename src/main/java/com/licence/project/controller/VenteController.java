package com.licence.project.controller;

import com.licence.project.Criteria.VenteCriteria;
import com.licence.project.controller.Api.VenteApi;
import com.licence.project.dto.LigneVenteDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.models.enumeration.StatutVente;
import com.licence.project.service.VenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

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
    public VenteDto findByDateVente(LocalDateTime date) {
        return venteService.findByDate(date);
    }

    @Override
    public List<VenteDto> findAllByStatutVente(StatutVente statutVente) {
        return venteService.findAllByStatut(statutVente);
    }

    @Override
    public String creerVente(VenteDto venteDto) {
        return venteService.creerVente(venteDto);
    }

    @Override
    public void delete(Long id) {
        venteService.delete(id);
    }

    @Override
    public VenteDto obtenirIdVente(Long id) {
        return venteService.obtenirId(id);
    }

    @Override
    public VenteDto modifierClientVente(Long idVente, Long idClient) {
        return venteService.modifierClient(idVente,idClient);
    }

    @Override
    public VenteDto updateQteVente(Long idVente, Long idLigVente, Integer quantite) {
        return venteService.updateQteVente(idVente, idLigVente, quantite);
    }

    @Override
    public VenteDto modifierProduit(Long idVente, Long idLigVente, Long idProd) {
        return venteService.modifierProduit(idVente, idLigVente, idProd);
    }

    @Override
    public VenteDto deleteProduitVente(Long idVente, Long idLigVente) {
        return venteService.deleteProduit(idVente, idLigVente);
    }

    @Override
    public VenteDto updateStatusVente(Long idVente, StatutVente statutVente) {
        return venteService.updateStatusVente(idVente, statutVente);
    }

    @Override
    public List<LigneVenteDto> findAllLigneVenteByVente(Long idVente) {
        return venteService.findAllLigneVenteByVente(idVente);
    }

    @Override
    public List<VenteDto> findAllVenteByCriteria(VenteCriteria criteria) {
        return venteService.findVenteByCriteria(criteria);
    }

    @Override
    public VenteDto updateVente(VenteDto venteDto) {
        return venteService.updateVente(venteDto);
    }
}

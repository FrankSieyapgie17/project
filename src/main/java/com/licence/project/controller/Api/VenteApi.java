package com.licence.project.controller.Api;

import com.licence.project.dto.VenteDto;
import com.licence.project.models.StatutVente;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@RequestMapping(path = "vente")
public interface VenteApi {

    @GetMapping(path = "liste")
    List<VenteDto> venteList();
    @GetMapping(path = "getDate")
    VenteDto findByDate(LocalDateTime date);
    @GetMapping(path = "getStatut")
    VenteDto findByStatut(StatutVente statutVente);
    @PostMapping(path = "create/vente")
    String creerVente(@RequestBody VenteDto venteDto);
    @PutMapping(path = "update/vente")
    String updateVente(VenteDto venteDto);
    @DeleteMapping(path = "delete/vente/{id}")
    void delete(@PathVariable Long  id);

    @GetMapping(path = "getId/vente")
    VenteDto obtenirId(@PathVariable Long id);
}

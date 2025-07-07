package com.licence.project.controller.Api;

import com.licence.project.Criteria.VenteCriteria;
import com.licence.project.dto.LigneVenteDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.models.enumeration.StatutVente;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/vente")
public interface VenteApi {

    @GetMapping(path = APP_ROOT + "/ventes/list")
    List<VenteDto> venteList();

    @GetMapping(path = APP_ROOT + "/ventes/getDateVente/{date}")
    VenteDto findByDateVente(@PathVariable LocalDateTime date);

    @GetMapping(path = APP_ROOT + "/ventes/getStatutVente/{statutVente}")
    List<VenteDto> findAllByStatutVente(@PathVariable StatutVente statutVente);

    @PostMapping(path = APP_ROOT + "/ventes/createVente")
    String creerVente(@RequestBody VenteDto venteDto);

    @DeleteMapping(path = APP_ROOT + "/ventes/deleteVente/{id}")
    void delete(@PathVariable Long  id);

    @GetMapping(path = APP_ROOT + "/ventes/getIdVente/{id}")
    VenteDto obtenirIdVente(@PathVariable Long id);

    @PatchMapping(path = APP_ROOT + "/ventes/update/clientVente/{idVente}/{idClient}")
    VenteDto modifierClientVente(@PathVariable Long idVente, @PathVariable Long idClient);

    @PatchMapping(path = APP_ROOT + "/ventes/update/quantiteVente/{idVente}/{idLigVente}/{quantite}")
    VenteDto updateQteVente(@PathVariable Long idVente,@PathVariable Long idLigVente,@PathVariable Integer quantite);

    @PatchMapping(path = APP_ROOT + "/ventes/update/produitVente/{idVente}/{idLigVente}/{idProd}")
    VenteDto modifierProduit(@PathVariable Long idVente,@PathVariable Long idLigVente,@PathVariable Long idProd);

    @PatchMapping(path = APP_ROOT + "/ventes/delProduitVente/{idVente}/{idLigVente}")
    VenteDto deleteProduitVente(@PathVariable Long idVente, @PathVariable Long idLigVente);

    @PatchMapping(path = APP_ROOT + "/ventes/update/statusVente/{idVente}/{statutVente}")
    VenteDto updateStatusVente(@PathVariable Long idVente,@PathVariable StatutVente statutVente);

    @GetMapping(path = APP_ROOT + "/ventes/all/ligneVente/{idVente}")
    List<LigneVenteDto> findAllLigneVenteByVente(@PathVariable Long idVente);

    @PostMapping(path = APP_ROOT + "/ventes/findByCriteria", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    List<VenteDto> findAllVenteByCriteria(@RequestBody VenteCriteria criteria);

    @PutMapping(path = APP_ROOT + "/ventes/updateVente")
    VenteDto updateVente(@RequestBody VenteDto venteDto);

}

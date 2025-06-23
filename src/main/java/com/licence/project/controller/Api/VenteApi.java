package com.licence.project.controller.Api;

import com.licence.project.dto.LigneVenteDto;
import com.licence.project.dto.VenteDto;
import com.licence.project.models.enumeration.StatutVente;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/vente")
@RequestMapping(path = "ventes")
public interface VenteApi {

    @GetMapping(path = "list")
    List<VenteDto> venteList();

    @GetMapping(path = "getDateVente/{date}")
    VenteDto findByDateVente(@PathVariable LocalDateTime date);

    @GetMapping(path = "getStatutVente/{statutVente}")
    List<VenteDto> findAllByStatutVente(@PathVariable StatutVente statutVente);

    @PostMapping(path = "createVente")
    String creerVente(@RequestBody VenteDto venteDto);

    @DeleteMapping(path = "deleteVente/{id}")
    void delete(@PathVariable Long  id);

    @GetMapping(path = "/vente/getIdVente/{id}")
    VenteDto obtenirIdVente(@PathVariable Long id);

    @PatchMapping(path = "update/clientVente/{idVente}/{idClient}")
    VenteDto modifierClientVente(@PathVariable Long idVente, @PathVariable Long idClient);

    @PatchMapping(path = "update/quantiteVente/{idVente}/{idLigVente}/{quantite}")
    VenteDto updateQteVente(@PathVariable Long idVente,@PathVariable Long idLigVente,@PathVariable Integer quantite);

    @PatchMapping(path = "update/produitVente/{idVente}/{idLigVente}/{idProd}")
    VenteDto modifierProduit(@PathVariable Long idVente,@PathVariable Long idLigVente,@PathVariable Long idProd);

    @PatchMapping(path = "delProduitVente/{idVente}/{idLigVente}")
    VenteDto deleteProduitVente(@PathVariable Long idVente, @PathVariable Long idLigVente);

    @PatchMapping(path = "update/statusVente/{idVente}/{statutVente}")
    VenteDto updateStatusVente(@PathVariable Long idVente,@PathVariable StatutVente statutVente);

    @GetMapping(path = "all/ligneVente/{idVente}")
    List<LigneVenteDto> findAllLigneVenteByVente(@PathVariable Long idVente);

}

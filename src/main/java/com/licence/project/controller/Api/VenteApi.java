package com.licence.project.controller.Api;

import com.licence.project.dto.LigneVenteDto;
import com.licence.project.dto.UtilisateurDto;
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

    @GetMapping(path = "getDate/{date}")
    VenteDto findByDate(@PathVariable LocalDateTime date);

    @GetMapping(path = "getStatut/{statutVente}")
    List<VenteDto> findAllByStatut(@PathVariable StatutVente statutVente);

    @PostMapping(path = "create/vente")
    String creerVente(@RequestBody VenteDto venteDto);

    @DeleteMapping(path = "delete/vente/{id}")
    void delete(@PathVariable Long  id);

    @GetMapping(path = "/vente/getId/{id}")
    VenteDto obtenirId(@PathVariable Long id);

    @PatchMapping(path = "update/client/{idVente}/{idClient}")
    VenteDto modifierClient(@PathVariable Long idVente,@PathVariable Long idClient);

    @PatchMapping(path = "update/quantite/{idVente}/{idLigVente}/{quantite}")
    VenteDto updateQteVente(@PathVariable Long idVente,@PathVariable Long idLigVente,@PathVariable Integer quantite);

    @PatchMapping(path = "update/produit/{idVente}/{idLigVente}/{idProd}")
    VenteDto modifierProduit(@PathVariable Long idVente,@PathVariable Long idLigVente,@PathVariable Long idProd);

    @PatchMapping(path = "del/{idVente}/{idLigVente}")
    VenteDto deleteProduit(@PathVariable Long idVente,@PathVariable Long idLigVente);

    @PatchMapping(path = "update/statusVente/{idVente}/{statutVente}")
    VenteDto updateStatusVente(@PathVariable Long idVente,@PathVariable StatutVente statutVente);

    @GetMapping(path = "all/ligneVente/{idVente}")
    List<LigneVenteDto> findAllLigneVenteByVente(@PathVariable Long idVente);

}

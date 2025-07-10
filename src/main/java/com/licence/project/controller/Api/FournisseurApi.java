package com.licence.project.controller.Api;

import com.licence.project.Criteria.FournisseurCriteria;
import com.licence.project.dto.FournisseurDto;
import com.licence.project.dto.FournisseurRapportDto;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/fourisseur")
public interface FournisseurApi {

    @GetMapping(path = APP_ROOT + "/fournisseurs/listeFourisseur")
    List<FournisseurDto> fournisseurList();

    @GetMapping(path = APP_ROOT + "/fournisseurs/getEmailFourisseur/{email}")
    FournisseurDto findByEmailFournisseur(@PathVariable String email);

    @GetMapping(path = APP_ROOT + "/fournisseurs/getNomFourisseur/{nom}")
    FournisseurDto findByNomFournisseur(@PathVariable String nom);

    @PostMapping(path = APP_ROOT + "/fournisseurs/createFourisseur")
    String creerFournisseur(@RequestBody FournisseurDto fournisseurDto);

    @PutMapping(path = APP_ROOT + "/fournisseurs/updateFourisseur")
    String updateFournisseur(@RequestBody FournisseurDto fournisseurDto);

    @DeleteMapping(path = APP_ROOT + "/fournisseurs/deleteFourisseur/{id}")
    void deleteFournisseur(@PathVariable Long  id);

    @GetMapping(path = APP_ROOT + "/fournisseurs/getIdFourisseur/{id}")
    FournisseurDto obtenirIdFournisseur(@PathVariable Long id);

    @PostMapping(path = APP_ROOT + "/fournisseurs/findByCriteria")
    List<FournisseurDto> findAllByCriteria(@RequestBody FournisseurCriteria fournisseurCriteria);

    @GetMapping(path = APP_ROOT + "fournisseurs/getRapport")
    List<FournisseurRapportDto> genererRapports(@RequestParam(required = false) String nom);
}

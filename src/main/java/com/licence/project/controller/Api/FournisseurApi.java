package com.licence.project.controller.Api;

import com.licence.project.dto.FournisseurDto;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/fourisseur")
@RequestMapping(path = "fournisseurs")
public interface FournisseurApi {

    @GetMapping(path = "/listeFourisseur")
    List<FournisseurDto> fournisseurList();

    @GetMapping(path = "/getEmailFourisseur/{email}")
    FournisseurDto findByEmailFournisseur(@PathVariable String email);

    @GetMapping(path = "/getNomFourisseur/{nom}")
    FournisseurDto findByNomFournisseur(@PathVariable String nom);

    @PostMapping(path = "createFourisseur")
    String creerFournisseur(@RequestBody FournisseurDto fournisseurDto);

    @PutMapping(path = "updateFourisseur")
    String updateFournisseur(@RequestBody FournisseurDto fournisseurDto);

    @DeleteMapping(path = "deleteFourisseur/{id}")
    void deleteFournisseur(@PathVariable Long  id);

    @GetMapping(path = "getIdFourisseur/{id}")
    FournisseurDto obtenirIdFournisseur(@PathVariable Long id);
}

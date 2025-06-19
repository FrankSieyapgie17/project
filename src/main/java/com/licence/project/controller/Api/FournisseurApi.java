package com.licence.project.controller.Api;

import com.licence.project.dto.FournisseurDto;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/fourisseur")
@RequestMapping(path = "fournisseurs")
public interface FournisseurApi {

    @GetMapping(path = "/liste")
    List<FournisseurDto> fournisseurList();

    @GetMapping(path = "/getEmail/{email}")
    FournisseurDto findByEmail(@PathVariable String email);

    @GetMapping(path = "/getNom/{nom}")
    FournisseurDto findByNom(@PathVariable String nom);

    @PostMapping(path = "create")
    String creerFournisseur(@RequestBody FournisseurDto fournisseurDto);

    @PutMapping(path = "update")
    String updateFournisseur(@RequestBody FournisseurDto fournisseurDto);

    @DeleteMapping(path = "delete/{id}")
    void delete(@PathVariable Long  id);

    @GetMapping(path = "getId/{id}")
    FournisseurDto obtenirId(@PathVariable Long id);
}

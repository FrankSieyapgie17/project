package com.licence.project.controller.Api;

import com.licence.project.dto.FournisseurDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(path = "fournisseur")
public interface FournisseurApi {

    @GetMapping(path = "liste")
    List<FournisseurDto> fournisseurList();
    @GetMapping(path = "getEmail")
    FournisseurDto findByEmail(String email);
    @GetMapping(path = "getNom")
    FournisseurDto findByNom(String nom);
    @PostMapping(path = "create")
    String creerFournisseur(@RequestBody FournisseurDto fournisseurDto);
    @PutMapping(path = "update")
    String updateFournisseur(@RequestBody FournisseurDto fournisseurDto);
    @DeleteMapping(path = "delete/{id}")
    void delete(@PathVariable Long  id);
    @GetMapping(path = "getId/{id}")
    FournisseurDto obtenirId(@PathVariable Long id);
}

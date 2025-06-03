package com.licence.project.controller.Api;

import com.licence.project.dto.ChandePasswordDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.UtilisateurRoleDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/utilisateur")
@RequestMapping(path = "utilisateurs")
public interface UtilisateurApi {

    @GetMapping(path = "liste")
    List<UtilisateurDto> utilisateurList();

    @GetMapping(path = "getId/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto findById(@PathVariable Long id);

    @PutMapping(path = "update")
    String update(@RequestBody UtilisateurDto utilisateurDto);

    @DeleteMapping(path = "delete/{id}")
    void delete(@PathVariable Long id);

    @PostMapping(path = "create")
    UtilisateurDto creer(@RequestBody UtilisateurDto utilisateurDto);

    @GetMapping(path = "getName/{name}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto findByNom(@PathVariable String name);

    @GetMapping(path = "getEmail/{email}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto findByEmail(@PathVariable String email);

    @PostMapping(path = "addRolesUser")
    String ajoutRoleUtilisateur(@RequestBody UtilisateurRoleDto utilisateurRoleDto);

    @PostMapping(path = "update/password")
    UtilisateurDto modifierModDePasse(@RequestBody ChandePasswordDto chandePasswordDto);


}

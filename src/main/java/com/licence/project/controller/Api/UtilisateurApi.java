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

    @GetMapping(path = "/liste")
    List<UtilisateurDto> utilisateurList();

    @GetMapping(path = "/getId/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto findById(@PathVariable Long id);

    @PatchMapping(path = "/update")
    String update(@RequestBody UtilisateurDto utilisateurDto);

    @DeleteMapping(path = "/delete/{id}")
    void delete(@PathVariable Long id);

    @PostMapping(path = "/create")
    UtilisateurDto creer(@RequestBody UtilisateurDto utilisateurDto);

    @GetMapping(path = "getName/{name}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto findByNom(@PathVariable String name);

    @GetMapping(path = "/getEmail/{email}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto findByEmail(@PathVariable String email);

    @PostMapping(path = "/addRolesUser")
    String ajoutRoleUtilisateur(@RequestBody UtilisateurRoleDto utilisateurRoleDto);

    @DeleteMapping(path = "/deleteRoleToUser/{idUser}/{idRole}")
    String deleteRolesUser(@PathVariable Long idUser,@PathVariable Long idRole);

    @PostMapping(path = "/changePassword")
    String modifierModDePasse(@RequestBody ChandePasswordDto chandePasswordDto);

    @GetMapping(path = "/resetPassword/{login}", produces = MediaType.APPLICATION_JSON_VALUE)
    String resetPassword(@PathVariable String login);

    @GetMapping(path = "/findByLogin/{login}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto findByLogin(@PathVariable String login);

    @GetMapping(path = "/getCurrentUser", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto getCurrentUser();

    @GetMapping(path = "/listRoleToUser/{idUser}", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurRoleDto listRoleToUser(@PathVariable Long idUser);


}

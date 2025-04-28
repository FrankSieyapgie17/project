package com.licence.project.controller.Api;

import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.UtilisateurRoleDto;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(path = "utilisateur")
public interface UtilisateurApi {

    @GetMapping(path = "liste")
    public List<UtilisateurDto> utilisateurList();

    @GetMapping(path = "getId/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public UtilisateurDto findById(@PathVariable Long id);

    @PutMapping(path = "update")
    public String update(@RequestBody UtilisateurDto utilisateurDto);

    @DeleteMapping(path = "delete/{id}")
    public void delete(@PathVariable Long id);

    @PostMapping(path = "create")
    public UtilisateurDto creer(@RequestBody UtilisateurDto utilisateurDto);

    @GetMapping(path = "getName", produces = MediaType.APPLICATION_JSON_VALUE)
    public UtilisateurDto findByNom(String name);

    @GetMapping(path = "getEmail", produces = MediaType.APPLICATION_JSON_VALUE)
    public UtilisateurDto findByEmail(String email);

    @PostMapping(path = "addRolesUser")
    String ajoutRoleUtilisateur(@RequestBody UtilisateurRoleDto utilisateurRoleDto);

}

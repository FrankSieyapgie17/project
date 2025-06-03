package com.licence.project.controller.Api;

import com.licence.project.dto.ClientDto;
import com.licence.project.dto.UtilisateurDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/client")
@RequestMapping(path = "clients")
public interface ClientApi {

    @GetMapping(path = "liste", consumes = MediaType.APPLICATION_JSON_VALUE)
    List<ClientDto> clientList();
    @GetMapping(path = "getEamil", consumes = MediaType.APPLICATION_JSON_VALUE)
    ClientDto findByEmail(String email);
    @GetMapping(path = "getNom")
    ClientDto findByNom(String nom);
    @PostMapping(path = "creer", consumes = MediaType.APPLICATION_JSON_VALUE)
    String creerClient(@RequestBody ClientDto clientDto, @RequestBody UtilisateurDto utilisateurDto);
    @PutMapping(path = "update")
    String updateClient(@RequestBody ClientDto clientDto);
    @DeleteMapping(path = "delete")
    void delete(@PathVariable Long  id);
    @GetMapping(path = "getId", consumes = MediaType.APPLICATION_JSON_VALUE)
    ClientDto obtenirId(Long id);
}

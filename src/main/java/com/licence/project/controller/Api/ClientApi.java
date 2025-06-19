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

    @GetMapping(path = "/liste", consumes = MediaType.APPLICATION_JSON_VALUE)
    List<ClientDto> clientList();

    @GetMapping(path = "/getEamil/{email}", consumes = MediaType.APPLICATION_JSON_VALUE)
    ClientDto findByEmail(@PathVariable String email);

    @GetMapping(path = "/getNom/{nom}")
    ClientDto findByNom(@PathVariable String nom);

    @PostMapping(path = "/creer", consumes = MediaType.APPLICATION_JSON_VALUE)
    String creerClient(@RequestBody ClientDto clientDto);

    @PutMapping(path = "/update")
    String updateClient(@RequestBody ClientDto clientDto);

    @DeleteMapping(path = "/delete/{id}")
    void delete(@PathVariable Long  id);

    @GetMapping(path = "/getId/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    ClientDto obtenirId(@PathVariable Long id);
}

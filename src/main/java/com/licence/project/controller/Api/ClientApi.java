package com.licence.project.controller.Api;

import com.licence.project.dto.ClientDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/client")
@RequestMapping(path = "clients")
public interface ClientApi {

    @GetMapping(path = "/listeClient", produces = MediaType.APPLICATION_JSON_VALUE)
    List<ClientDto> clientList();

    @GetMapping(path = "/getEamilClient/{email}", produces = MediaType.APPLICATION_JSON_VALUE)
    ClientDto findByEmailClient(@PathVariable String email);

    @GetMapping(path = "/getNomClient/{nom}")
    ClientDto findByNomClient(@PathVariable String nom);

    @PostMapping(path = "/creerClient", consumes = MediaType.APPLICATION_JSON_VALUE)
    String creerClient(@RequestBody ClientDto clientDto);

    @PutMapping(path = "/updateClient")
    String updateClient(@RequestBody ClientDto clientDto);

    @DeleteMapping(path = "/deleteClient/{id}")
    void deleteClient(@PathVariable Long  id);

    @GetMapping(path = "/getIdClient/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    ClientDto obtenirIdClient(@PathVariable Long id);
}

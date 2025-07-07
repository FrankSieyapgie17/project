package com.licence.project.controller.Api;

import com.licence.project.Criteria.ClientCriteria;
import com.licence.project.dto.ClientDto;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/client")
public interface ClientApi {

    @GetMapping(path = APP_ROOT + "/clients/listeClient", produces = MediaType.APPLICATION_JSON_VALUE)
    List<ClientDto> clientList();

    @GetMapping(path = APP_ROOT + "/clients/getEamilClient/{email}", produces = MediaType.APPLICATION_JSON_VALUE)
    ClientDto findByEmailClient(@PathVariable String email);

    @GetMapping(path = APP_ROOT + "/clients/getNomClient/{nom}")
    ClientDto findByNomClient(@PathVariable String nom);

    @PostMapping(path = APP_ROOT + "/clients/creerClient", consumes = MediaType.APPLICATION_JSON_VALUE)
    String creerClient(@RequestBody ClientDto clientDto);

    @PutMapping(path = APP_ROOT + "/clients/updateClient")
    String updateClient(@RequestBody ClientDto clientDto);

    @DeleteMapping(path = APP_ROOT + "/clients/deleteClient/{id}")
    void deleteClient(@PathVariable Long  id);

    @GetMapping(path = APP_ROOT + "/clients/getIdClient/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    ClientDto obtenirIdClient(@PathVariable Long id);

    @PostMapping(path = APP_ROOT + "/clients/findByCriteria")
    List<ClientDto> findBAllyCriteria(@RequestBody ClientCriteria clientCriteria);
}

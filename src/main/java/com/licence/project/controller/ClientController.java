package com.licence.project.controller;

import com.licence.project.Criteria.ClientCriteria;
import com.licence.project.controller.Api.ClientApi;
import com.licence.project.dto.ClientDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ClientController implements ClientApi {

    private final ClientService clientService;
    @Override
    public List<ClientDto> clientList() {
        return clientService.clientList();
    }

    @Override
    public ClientDto findByEmailClient(String email) {
        return clientService.findByEmail(email);
    }

    @Override
    public ClientDto findByNomClient(String nom) {
        return clientService.findByNom(nom);
    }

    @Override
    public String creerClient(ClientDto clientDto) {
        return clientService.creerClient(clientDto);
    }

    @Override
    public String updateClient(ClientDto clientDto) {
        return clientService.updateCLient(clientDto);
    }

    @Override
    public void deleteClient(Long id) {
        clientService.delete(id);
    }

    @Override
    public ClientDto obtenirIdClient(Long id) {
        return clientService.obtenirId(id);
    }

    @Override
    public List<ClientDto> findBAllyCriteria(ClientCriteria clientCriteria) {
        return clientService.findByCriteria(clientCriteria);
    }
}

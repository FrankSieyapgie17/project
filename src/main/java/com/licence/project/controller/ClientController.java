package com.licence.project.controller;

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

    private ClientService clientService;
    @Override
    public List<ClientDto> clientList() {
        return clientService.clientList();
    }

    @Override
    public ClientDto findByEmail(String email) {
        return clientService.findByEmail(email);
    }

    @Override
    public ClientDto findByNom(String nom) {
        return clientService.findByNom(nom);
    }

    @Override
    public String creerClient(ClientDto clientDto, UtilisateurDto utilisateurDto) {
        return clientService.creerClient(clientDto, utilisateurDto);
    }

    @Override
    public String updateClient(ClientDto clientDto) {
        return clientService.updateCLient(clientDto);
    }

    @Override
    public void delete(Long id) {
        clientService.obtenirId(id);
    }

    @Override
    public ClientDto obtenirId(Long id) {
        return clientService.obtenirId(id);
    }
}

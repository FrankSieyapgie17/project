package com.licence.project.service;

import com.licence.project.Criteria.ClientCriteria;
import com.licence.project.dto.ClientDto;
import com.licence.project.dto.UtilisateurDto;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ClientService {
    List<ClientDto> clientList();
    ClientDto findByEmail(String email);
    ClientDto findByNom(String nom);
    String creerClient(ClientDto clientDto);
    String updateCLient(ClientDto clientDto);
    void delete(Long  id);
    ClientDto obtenirId(Long id);
    List<ClientDto> findByCriteria(ClientCriteria clientCriteria);
}

package com.licence.project.service;

import com.licence.project.dto.ClientDto;
import com.licence.project.dto.UtilisateurDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ClientService {
    List<ClientDto> clientList();
    ClientDto findByEmail(String email);
    ClientDto findByNom(String nom);
    String creerClient(ClientDto clientDto, UtilisateurDto utilisateurDto);
    String updateCLient(ClientDto clientDto);
    void delete(Long  id);
    ClientDto obtenirId(Long id);
}

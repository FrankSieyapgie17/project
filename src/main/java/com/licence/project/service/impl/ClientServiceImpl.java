package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.dto.ClientDto;
import com.licence.project.mapper.ClientMapper;
import com.licence.project.models.Client;
import com.licence.project.repository.ClientRepository;
import com.licence.project.service.ClientService;
import com.licence.project.validator.ClientValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Slf4j
@RequiredArgsConstructor
@Service
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;
    private final ClientValidator clientValidator;
    @Override
    public List<ClientDto> clientList() {
        return clientRepository.findAll()
                .stream().map(clientMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ClientDto findByEmail(String email) {
        if(!StringUtils.hasLength(email)){
            log.error("Email introuvble");
            return null;
        }
        Optional<Client> opClient = clientRepository.findClientByEmail(email);
        ClientDto oclientDto = clientMapper.toDto(opClient.get());
        return Optional.of(oclientDto).
                orElseThrow(()-> new EntityNotFoundException("le client dont l'email est  " + email + " est introuvable", ErrorCodes.CLIENT_NOT_FOUND));
    }

    @Override
    public ClientDto findByNom(String nom) {
        if(!StringUtils.hasLength(nom)){
            log.error("Nom introuvble");
            return null;
        }
        Optional<Client> opClient = clientRepository.findClientByEmail(nom);
        ClientDto oclientDto = clientMapper.toDto(opClient.get());
        return Optional.of(oclientDto).
                orElseThrow(()-> new EntityNotFoundException("le client dont le nom est " + nom + " est introuvable", ErrorCodes.CLIENT_NOT_FOUND));
    }

    @Override
    public String creerClient(ClientDto clientDto) {
        List<String> errors = clientValidator.validation(clientDto);
        if(!errors.isEmpty()){
            log.error("Invalid Client {}", clientDto);
            throw new InvalidEntity("Les informations de ce client ne sont pas valides", ErrorCodes.INVALID_CLIENT, errors);
        }

             clientMapper.toDto(clientRepository.save(clientMapper.toEntity(clientDto)));
        return "Utilisateur créé avec succès";
    }

    @Override
    public String updateCLient( ClientDto clientDto) {
        if(clientDto.getId()!=null){
            clientMapper.toDto(clientRepository.save(clientMapper.toEntity(clientDto)));
        }

        return "mise à jour effectuée";
    }

    @Override
    public void delete(Long id) {
        if(id == null){
            log.error("l'Id " + id + "est introuvable");
            return;
        }
        clientRepository.deleteById(id);
    }

    @Override
    public ClientDto obtenirId(Long id) {
        if(id == null){
            log.error("Client Introuvable");
            return null;
        }
        Optional<Client> optional = clientRepository.findById(id);
        ClientDto clientDto = clientMapper.toDto(optional.get());
        return Optional.of(clientDto).orElseThrow(()->
                new EntityNotFoundException("Le client dont l'id est " + id + "est introuvable dans la base de données",ErrorCodes.CLIENT_NOT_FOUND));
    }

}

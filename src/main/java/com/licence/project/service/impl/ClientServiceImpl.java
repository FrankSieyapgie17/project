package com.licence.project.service.impl;

import com.licence.project.Criteria.ClientCriteria;
import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Utils.MethodeUtils;
import com.licence.project.Utils.ServiceUtils;
import com.licence.project.dto.ClientDto;
import com.licence.project.dto.LogDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.mapper.ClientMapper;
import com.licence.project.mapper.LogMapper;
import com.licence.project.mapper.UtilisateurMapper;
import com.licence.project.models.Client;
import com.licence.project.models.Log;
import com.licence.project.repository.ClientRepository;
import com.licence.project.repository.LogRepository;
import com.licence.project.service.ClientService;
import com.licence.project.service.LogService;
import com.licence.project.specification.ClientSpecification;
import com.licence.project.specification.MarqueSpecification;
import com.licence.project.validator.ClientValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;
    private final LogService logService;
    private final ServiceUtils serviceUtils;
    private final UtilisateurMapper utilisateurMapper;
    private final LogRepository logRepository;

    @Override
    public List<ClientDto> clientList() {
        return clientRepository.findAll()
                .stream().map(clientMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ClientDto findByEmail(String email) {
        if (!StringUtils.hasLength(email)) {
            log.error("Email introuvble");
            return null;
        }
        return clientRepository.findClientByEmail(email)
                .map(clientMapper::toDto).orElseThrow(() ->
                        new EntityNotFoundException("le client dont l'email est" + email + " est introuvable", ErrorCodes.CLIENT_NOT_FOUND));
    }

    @Override
    public ClientDto findByNom(String nom) {
        if (!StringUtils.hasLength(nom)) {
            log.error("Nom introuvble");
            return null;
        }
        return clientRepository.findClientByNom(nom)
                .map(clientMapper::toDto).orElseThrow(() ->
                        new EntityNotFoundException("le client dont le nom est " + nom + " est introuvable", ErrorCodes.CLIENT_NOT_FOUND));
    }

    @Override
    public String creerClient(ClientDto clientDto) {
        List<String> errors = ClientValidator.validation(clientDto);
        if (!errors.isEmpty()) {
            log.error("Invalid Client {}", clientDto);
            throw new InvalidEntity("Les informations de ce client ne sont pas valides", ErrorCodes.INVALID_CLIENT, errors);
        }

        clientMapper.toDto(clientRepository.save(clientMapper.toEntity(clientDto)));
        Log logeur = logService.logAction("Creation du Client : " + clientDto.getNom(), "Enregistrement d'un client", "table Client", utilisateurMapper.toDto(serviceUtils.currentUser()));
       logRepository.save(logeur);
        return "Utilisateur créé avec succès";
    }

    @Override
    public String updateCLient(ClientDto clientDto) {
        if (clientDto.getId() != null) {
            clientMapper.toDto(clientRepository.save(clientMapper.toEntity(clientDto)));
            Log loggeur = logService.logAction("Modification des informations du Client : " + clientDto.getNom(), "Modification d'un client", "table Client", utilisateurMapper.toDto(serviceUtils.currentUser()));
            logRepository.save(loggeur);
        }
        return "mise à jour effectuée";
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            log.error("l'Id " + id + "est introuvable");
            return;
        }
        clientRepository.deleteById(id);
    }

    @Override
    public ClientDto obtenirId(Long id) {
        if (id == null) {
            log.error("Client Introuvable");
            return null;
        }
        return clientRepository.findById(id)
                .map(clientMapper::toDto).orElseThrow(() ->
                        new EntityNotFoundException("Le client dont l'id est " + id + "est introuvable dans la base de données", ErrorCodes.CLIENT_NOT_FOUND));
    }

    @Override
    public List<ClientDto> findByCriteria(ClientCriteria criteria) {
        Pageable p = MethodeUtils.findAllByCriteria(criteria.getClassement(), criteria.getTypeClassement(), criteria.getLimite(), criteria);
        return clientMapper.toDto(
                clientRepository.findAll(ClientSpecification.getSpecification(criteria), p).getContent());
    }
}

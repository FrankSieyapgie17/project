package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.dto.CmdClientDto;
import com.licence.project.mapper.CmdClientMapper;
import com.licence.project.models.Client;
import com.licence.project.models.CmdClient;
import com.licence.project.models.Produits;
import com.licence.project.models.StatusCmd;
import com.licence.project.repository.ClientRepository;
import com.licence.project.repository.CmdClientRepositry;
import com.licence.project.repository.ProduitsRepository;
import com.licence.project.service.CmdClientService;
import com.licence.project.validator.CmdClientValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@Service
public class CmdClientServiceImpl implements CmdClientService {

    private final CmdClientRepositry cmdClientRepositry;
    private CmdClientMapper cmdClientMapper;
    private CmdClientValidator cmdClientValidator;
    private final ClientRepository clientRepository;
    private final ProduitsRepository produitsRepository;

    @Override
    public List<CmdClientDto> CmdClientList() {
        return this.cmdClientRepositry.findAll()
                .stream().map(cmdClientMapper::toDto)
                .collect(Collectors.toList()) ;
    }

    @Override
    public CmdClientDto findByStatusCmd(StatusCmd statusCmd){
        if(statusCmd == null){
            log.error("Commande(s) introuvable(s)");
            return null;
        }
        Optional<CmdClient> opStatusCmd = this.cmdClientRepositry.findByStatusCmd(statusCmd);
        CmdClientDto opStatusDB = this.cmdClientMapper.toDto(opStatusCmd.get());


        return Optional.of(opStatusDB).orElseThrow(()->
                new EntityNotFoundException("Il y'a pas de commande" + statusCmd + "pour le moment", ErrorCodes.COMMANDE_NOT_FOUND));
    }

    @Override
    public CmdClientDto creer(CmdClientDto cmdClientDto) {
        List<String> errors = this.cmdClientValidator.validation(cmdClientDto);
        if(!errors.isEmpty()){
            log.error("cette commande est invalide {}", cmdClientDto);
            throw new InvalidEntity("Cette Commande est invalid", ErrorCodes.INVALID_COMMANDE, errors);
        }

        Optional<Client> client = clientRepository.findById(cmdClientDto.getClientDto().getId());
        if(client.isEmpty()){
            log.error("Nous ne trouvons aucun client avec cette id ");
            throw new EntityNotFoundException("Aucun client avec l'id " + cmdClientDto.getClientDto().getId() + " n'est trouvé dans notre système");
        }

        List<String> errorsProduits = new ArrayList<>();

        if(cmdClientDto.getProduitsDto() != null){
            Optional<Produits> produits = produitsRepository.findById(cmdClientDto.getProduitsDto().getId());
            if(produits.isEmpty()) {
                errorsProduits.add("Le produit avce l'id " + cmdClientDto.getProduitsDto().getId() + "est inexistant dans ce système");
            }
            else {
                errorsProduits.add("Il est impossible d'enregistrer un produit avec un identifiant null");
            }

        }
        return this.cmdClientMapper
                .toDto(this.cmdClientRepositry
                        .save(this.cmdClientMapper.toEntity(cmdClientDto)));
    }

    @Override
    public String modidifierCmd(CmdClientDto cmdClientDto) {
       if(cmdClientDto.getId() != null){
           cmdClientMapper
                   .toDto(cmdClientRepositry
                           .save(cmdClientMapper.toEntity(cmdClientDto)));
        }
        return "Mise à jour effectuée avec succès";
    }

    @Override
    public CmdClientDto obtenirId(Long id) {
        if(id == null){
            log.error("Commande introvable");
            return null;
        }

        Optional<CmdClient> cmdBD = this.cmdClientRepositry.findById(id);
        CmdClientDto cmdDto = this.cmdClientMapper.toDto(cmdBD.get());

        return Optional.of(this.cmdClientMapper.toDto(this.cmdClientMapper.toEntity(cmdDto))).orElseThrow(() ->
                new EntityNotFoundException("La commande client ayant pour id" + id + "est introuvable", ErrorCodes.COMMANDE_NOT_FOUND));
    }

    @Override
    public void deleteCmd(Long id) {
        if(id == null){
            log.error("La commande du client dont l'identifiant est" + id + "est introuvable");
            return ;
        } else {
            this.cmdClientRepositry.deleteById(id);
        }
    }
}

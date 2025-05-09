package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.dto.ClientDto;
import com.licence.project.dto.CmdClientDto;
import com.licence.project.dto.ProduitsDto;
import com.licence.project.dto.StockageDto;
import com.licence.project.mapper.ClientMapper;
import com.licence.project.mapper.CmdClientMapper;
import com.licence.project.mapper.ProduitsMapper;
import com.licence.project.models.*;
import com.licence.project.repository.ClientRepository;
import com.licence.project.repository.CmdClientRepositry;
import com.licence.project.repository.ProduitsRepository;
import com.licence.project.repository.VenteRepository;
import com.licence.project.service.CmdClientService;
import com.licence.project.service.StockageService;
import com.licence.project.validator.CmdClientValidator;
import com.licence.project.validator.ProduitsValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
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
    private ClientMapper clientMapper;
    private final ProduitsMapper produitsMapper;
    private final StockageService stockageService;
    private CmdClientValidator cmdClientValidator;
    private final ClientRepository clientRepository;
    private final ProduitsRepository produitsRepository;
    private final VenteRepository venteRepository;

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

        if(cmdClientDto.getId() != null && cmdClientDto.commandeLivree()){
            log.error("Vous ne pouvez pas modifier une commande lorsq'elle est déjà livrée");
            throw  new InvalidOperationException("Impossible de modifier une commande lorsq'elle est déjà livrée " + cmdClientDto.getClientDto().getId() + " n'est trouvé dans notre système", ErrorCodes.COMMANDE_NON_MODIFIABLE);
        }

        Optional<Client> client = clientRepository.findById(cmdClientDto.getClientDto().getId());
        if(client.isEmpty()){
            log.error("Nous ne trouvons aucun client avec cette id ");
            throw new EntityNotFoundException("Aucun client avec l'id " + cmdClientDto.getClientDto().getId() + " n'est trouvé dans notre système", ErrorCodes.CLIENT_NOT_FOUND);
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

        // Modification du status d'une commande
    @Override
    public String modidifierStatusCmd(Long idCmd, StatusCmd statusCmd) {
       checkIdCmd(idCmd);
       if(!StringUtils.hasLength(String.valueOf(statusCmd))){
           log.error("Le status de la commande client est null");
           throw  new InvalidOperationException("Impossible de modifier le status d'une commande dont l'ID est null " + idCmd + " n'est trouvé dans notre système", ErrorCodes.COMMANDE_NON_MODIFIABLE);
       }

       CmdClientDto cmdClientDto = obtenirId(idCmd);

        if(cmdClientDto.commandeLivree()){
            log.error("Vous ne pouvez pas modifier une commande lorsq'elle est déjà livrée");
            throw  new InvalidOperationException("Impossible de modifier une commande lorsq'elle est déjà livrée " + cmdClientDto.getClientDto().getId() + " n'est trouvé dans notre système", ErrorCodes.COMMANDE_NON_MODIFIABLE);
        }

        cmdClientDto.setStatusCmd(statusCmd);
        CmdClientDto savedCmd = cmdClientMapper.toDto(cmdClientRepositry.save(cmdClientMapper.toEntity(cmdClientDto)));
        if(cmdClientDto.commandeLivree()) {
            updateStockage(idCmd);
        }
        return "La mise à jour de cette commande a été effectuée avec succès";
    }

    //Modifier la quantite d'une commande
    @Override
    public CmdClientDto modifierQuantiteCmd(Long idCmd, BigDecimal quantite) {
        checkIdCmd(idCmd);

        CmdClientDto cmdClientDto = obtenirId(idCmd);

        if(cmdClientDto.commandeLivree()){
            log.error("Vous ne pouvez pas modifier une commande lorsq'elle est déjà livrée");
            throw  new InvalidOperationException("Impossible de modifier une commande lorsq'elle est déjà livrée " + cmdClientDto.getClientDto().getId() + " n'est trouvé dans notre système", ErrorCodes.COMMANDE_NON_MODIFIABLE);
        }

        if(quantite == null || quantite.compareTo(BigDecimal.ZERO) == 0){
            log.error("la quantité est nulle");
            throw  new InvalidOperationException("Impossible de modifier la commande avec une quantite null ", ErrorCodes.COMMANDE_NON_MODIFIABLE);
        }

        cmdClientDto.setQuantite(quantite);

        cmdClientMapper.toDto(cmdClientRepositry.save(cmdClientMapper.toEntity(cmdClientDto)));
        return cmdClientDto;
    }

    // Modification  du client ayant passé une commande
    @Override
    public CmdClientDto modifierClient(Long idCmd, Long idClient) {
       checkIdCmd(idCmd);
       checkIdClient(idClient);
        CmdClientDto cmdClientDto = obtenirId(idCmd);

        if(cmdClientDto.commandeLivree()){
            log.error("Vous ne pouvez pas modifier une commande lorsq'elle est déjà livrée");
            throw new InvalidOperationException("Impossible de modifier une commande lorsq'elle est déjà livrée " + cmdClientDto.getClientDto().getId() + " n'est trouvé dans notre système", ErrorCodes.COMMANDE_NON_MODIFIABLE);
        }

        Optional<Client> opClient = clientRepository.findById(idClient);
        if(opClient.isEmpty()){
            log.error("Nous ne trouvons aucun client avec cette id ");
            throw new EntityNotFoundException("Aucun client avec l'id " + idClient + " n'est trouvé dans notre système", ErrorCodes.CLIENT_NOT_FOUND);
        }
        ClientDto dto = clientMapper.toDto(opClient.get());
         cmdClientDto.setClientDto(dto);

        return cmdClientMapper.toDto(cmdClientRepositry.save(cmdClientMapper.toEntity(cmdClientDto)));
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

    // Methode de modification d'un produit dans une commande
    @Override
    public CmdClientDto modifierProduit(Long idCmd, Long idProd) {
        checkIdCmd(idCmd);

        CmdClientDto cmdClientDto = checkStatusCmd(idCmd);

        Optional<CmdClient> opCmdClient = cmdClientRepositry.findById(idCmd);

        Optional<Produits> opProd = produitsRepository.findById(idProd);
        ProduitsDto opProduitDto = produitsMapper.toDto(opProd.get());

        if(opProd.isEmpty()){
            log.error("Aucun produit n'a été trouvé avec cet ID");
            throw new EntityNotFoundException("Aucun produit avec l'id " + idProd + " n'est trouvé dans notre système", ErrorCodes.PRODUCT_NOT_FOUND);
        }

        List<String> errors = ProduitsValidator.validation(produitsMapper.toDto(opProd.get()));
        if (!errors.isEmpty()){
            throw new InvalidEntity("le produit est invalide", ErrorCodes.INVALID_PRODUCT, errors);
        }

        CmdClientDto opCmdClientDto = cmdClientMapper.toDto(opCmdClient.get());
        opCmdClientDto.setProduitsDto(opProduitDto );
        return cmdClientDto;
    }

    @Override
    public String deleteProd(Long idCmd, Long idProd) {
        checkIdCmd(idCmd);
        checkIdProduit(idProd);

        CmdClientDto cmdClientDto = checkStatusCmd(idCmd);

        obtenirId(idProd);
        produitsRepository.deleteById(idProd);

        return "Produit supprimé avec succès";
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

    private void checkIdCmd(Long idCmd){
        if(idCmd != null){
            log.error("Commande client est nulle");
            throw  new InvalidOperationException("Impossible de modifier une commande dont l'ID est null " + idCmd + " n'est trouvé dans notre système", ErrorCodes.COMMANDE_NON_MODIFIABLE);
        }
    }

    private void checkIdClient(Long idClient){
        if(idClient != null){
            log.error("L'ID du client est null");
            throw new InvalidOperationException("Impossible de modifier une commande d'un client dont l'ID dfe ce client est null ", ErrorCodes.COMMANDE_NON_MODIFIABLE);
        }
    }

    private void checkIdProduit(Long idProd){
        if(idProd != null){
            log.error("l'ID du produit est nulle");
            throw  new InvalidOperationException("Impossible de modifier un produit dont l'ID est null ", ErrorCodes.COMMANDE_NON_MODIFIABLE);
        }
    }

    private CmdClientDto checkStatusCmd(Long idCmd){
        CmdClientDto cmdClientDto = obtenirId(idCmd);
        if(cmdClientDto.commandeLivree()){
            log.error("Vous ne pouvez pas modifier une commande lorsq'elle est déjà livrée");
            throw  new InvalidOperationException("Impossible de modifier une commande lorsq'elle est déjà livrée " + cmdClientDto.getClientDto().getId() + " n'est trouvé dans notre système", ErrorCodes.COMMANDE_NON_MODIFIABLE);
        }
        return null;
    }

    private void updateStockage (Long idProd) {
        List<Vente> ventes = venteRepository.findAllByProduits(idProd);
        ventes.forEach(vend -> {
            StockageDto stockageDto = StockageDto.builder()
                    .produitsDto(produitsMapper.toDto(vend.getProduits()))
                    .quantite(vend.getQuantite())
                    .sourceStock(SourceStock.Cmd_Client)
                    .typeStock(TypeStock.SORTIE)
                    .lastStockageDate(vend.getDateVente())
                    .build();

            stockageService.removStock(stockageDto);
                }
                );
    }
}

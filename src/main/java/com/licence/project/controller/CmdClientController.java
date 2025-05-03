package com.licence.project.controller;

import com.licence.project.controller.Api.CmdClientApi;
import com.licence.project.dto.CmdClientDto;
import com.licence.project.models.CmdClient;
import com.licence.project.models.StatusCmd;
import com.licence.project.repository.CmdClientRepositry;
import com.licence.project.service.CmdClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
@RestController
public class CmdClientController implements CmdClientApi {

    private final CmdClientService cmdClientService;
    private final CmdClientRepositry cmdClientRepositry;
    @Override
    public List<CmdClientDto> CmdClientList() {
        return this.cmdClientService.CmdClientList();
    }

    @Override
    public CmdClientDto findByStatusCmd(StatusCmd statusCmd) {
        return this.cmdClientService.findByStatusCmd(statusCmd);
    }

    @Override
    public void deleteCmd(Long id) {
        this.cmdClientService.deleteCmd(id);
    }

    @Override
    public String deleteProd(Long idCmd, Long idProd) {
        return cmdClientService.deleteProd(idCmd, idProd);
    }

    @Override
    public CmdClientDto creer(CmdClientDto cmdClientDto) {
        return this.cmdClientService.creer(cmdClientDto);
    }

    @Override
    public String modidifierStatusCmd(Long idCmd, StatusCmd statusCmd) {
        return cmdClientService.modidifierStatusCmd(idCmd ,statusCmd);
    }

    @Override
    public CmdClientDto modifierQuantiteCmd(Long idCmd, BigDecimal quantite) {
        return cmdClientService.modifierQuantiteCmd(idCmd, quantite);
    }

    @Override
    public CmdClientDto modifierClient(Long idCmd, Long idClient) {
        return cmdClientService.modifierClient(idCmd, idClient);
    }

    @Override
    public CmdClientDto modifierProduit(Long idCmd, Long idProd) {
        return cmdClientService.modifierProduit(idCmd, idProd);
    }

    @Override
    public CmdClientDto obtenirId(Long id) {
        return this.cmdClientService.obtenirId(id);
    }
}

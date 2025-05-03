package com.licence.project.service;

import com.licence.project.dto.CmdClientDto;
import com.licence.project.models.StatusCmd;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public interface CmdClientService {

    public List<CmdClientDto> CmdClientList();
    public CmdClientDto findByStatusCmd(StatusCmd statusCmd);
    public void deleteCmd(Long id);
    public CmdClientDto creer(CmdClientDto cmdClientDto);
    public String modidifierStatusCmd(Long idCmd, StatusCmd statusCmd);

    public CmdClientDto modifierQuantiteCmd(Long idCmd, BigDecimal quantite);
    public CmdClientDto modifierClient(Long idCmd, Long idClient);

    public CmdClientDto modifierProduit(Long  idCmd, Long idProd);
    public String deleteProd(Long idCmd, Long idProd);

    public CmdClientDto obtenirId(Long id);

}

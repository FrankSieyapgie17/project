package com.licence.project.service;

import com.licence.project.dto.CmdClientDto;
import com.licence.project.models.enumeration.StatusCmd;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public interface CmdClientService {

    List<CmdClientDto> CmdClientList();
    CmdClientDto findByStatusCmd(StatusCmd statusCmd);
    void deleteCmd(Long id);
    CmdClientDto creer(CmdClientDto cmdClientDto);
    String modidifierStatusCmd(Long idCmd, StatusCmd statusCmd);

    CmdClientDto modifierQuantiteCmd(Long idCmd, BigDecimal quantite);
    CmdClientDto modifierClient(Long idCmd, Long idClient);

    CmdClientDto modifierProduit(Long  idCmd, Long idProd);
    String deleteProd(Long idCmd, Long idProd);

    CmdClientDto obtenirId(Long id);

}

package com.licence.project.service;

import com.licence.project.dto.CmdClientDto;
import com.licence.project.models.StatusCmd;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CmdClientService {

    public List<CmdClientDto> CmdClientList();
    public CmdClientDto findByStatusCmd(StatusCmd statusCmd);
    public void deleteCmd(Long id);
    public CmdClientDto creer(CmdClientDto cmdClientDto);
    public String modidifierCmd(CmdClientDto cmdClientDto);

    public CmdClientDto obtenirId(Long id);

}

package com.licence.project.controller.Api;

import com.licence.project.dto.CmdClientDto;
import com.licence.project.models.CmdClient;
import com.licence.project.models.StatusCmd;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(path = "commandeClient")
public interface CmdClientApi {
    @GetMapping(path = "liste")
    public List<CmdClientDto> CmdClientList();
    @GetMapping(path = "status", produces = MediaType.APPLICATION_JSON_VALUE)
    public CmdClientDto findByStatusCmd(StatusCmd statusCmd);
    @DeleteMapping(path = "delete/{id}")
    public void deleteCmd(@PathVariable Long id);
    @PostMapping(path = "create", consumes = MediaType.APPLICATION_JSON_VALUE)
    public CmdClientDto creer(@RequestBody CmdClientDto cmdClientDto);
    @PutMapping(path = "update")
    public String modidifierCmd(@RequestBody CmdClientDto cmdClientDto);

    @GetMapping(path = "getbyid", produces = MediaType.APPLICATION_JSON_VALUE)
    public CmdClientDto obtenirId(@PathVariable Long id);
}

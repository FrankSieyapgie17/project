package com.licence.project.controller.Api;

import com.licence.project.dto.CmdClientDto;
import com.licence.project.models.enumeration.StatusCmd;
import io.swagger.annotations.Api;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;


@Api(APP_ROOT + "/commandeClient")
@RequestMapping(path = "commandeClients")
public interface CmdClientApi {
    @GetMapping(path = "listeCommandeClient")
    public List<CmdClientDto> CmdClientList();

    @GetMapping(path = "statusCommandeClient", produces = MediaType.APPLICATION_JSON_VALUE)
    public CmdClientDto findByStatusCmd(StatusCmd statusCmd);

    @DeleteMapping(path = "deleteCommandeClient/{id}")
    public void deleteCmd(@PathVariable Long id);

    @DeleteMapping(path = "deleteCommandeClient/{idCmd}/{idProd}")
    public String deleteProd(@PathVariable Long idCmd,@PathVariable Long idProd);

    @PostMapping(path = "createCommandeClient", consumes = MediaType.APPLICATION_JSON_VALUE)
    public CmdClientDto creer(@RequestBody CmdClientDto cmdClientDto);

    @PatchMapping(path = "updateStatusCommandeClient/{idCmd}/{statusCmd}")
    public String modidifierStatusCmd(@PathVariable Long idCmd ,@PathVariable StatusCmd statusCmd);

    @PatchMapping(path = "updateQuantiteCommandeClient/{idCmd}/{quantite}")
    public CmdClientDto modifierQuantiteCmd(@PathVariable Long idCmd, @PathVariable BigDecimal quantite);

    @PatchMapping(path = "updateClientCommandeClient/{idCmd}/{idClient}")
    public CmdClientDto modifierClient(@PathVariable Long idCmd, @PathVariable Long idClient);

    @PatchMapping(path = "updateProduitCommandeClient/{idCmd}/{idProd}")
    public CmdClientDto modifierProduit(@PathVariable Long  idCmd, @PathVariable Long idProd);

    @GetMapping(path = "getbyid", produces = MediaType.APPLICATION_JSON_VALUE)
    public CmdClientDto obtenirId(@PathVariable Long id);
}

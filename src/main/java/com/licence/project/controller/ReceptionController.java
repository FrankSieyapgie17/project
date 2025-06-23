package com.licence.project.controller;

import com.licence.project.controller.Api.ReceptionApi;
import com.licence.project.dto.ProduitRecuDto;
import com.licence.project.dto.ReceptionDto;
import com.licence.project.service.ReceptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReceptionController implements ReceptionApi {

    private final ReceptionService receptionService;
    @Override
    public List<ReceptionDto> receptionList() {
        return this.receptionService.receptionList();
    }

    @Override
    public void deleteReception(Long id) {
        this.receptionService.deleteCmd(id);
    }

    @Override
    public ReceptionDto creerReception(ReceptionDto receptionDto) {
        return this.receptionService.creer(receptionDto);
    }

    @Override
    public ReceptionDto getByIdReception(Long id) {
        return this.receptionService.obtenirId(id);
    }

    @Override
    public ReceptionDto addProdToReception(Long idRecep, ProduitRecuDto produitRecuDto) {
        return receptionService.addProdToReception(idRecep,produitRecuDto);
    }

    @Override
    public String removeProdToReception(Long idRecep, Long prodId) {
        return receptionService.removeProdToReception(idRecep,prodId);
    }

    @Override
    public ReceptionDto updateQtProdToRecep(Long idRecep, Long ProdId, Integer newQte) {
        return receptionService.updateQtProdToRecep(idRecep,ProdId,newQte);
    }
}

package com.licence.project.controller;

import com.licence.project.controller.Api.ReceptionApi;
import com.licence.project.dto.ReceptionDto;
import com.licence.project.models.Reception;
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
    public void deleteCmd(Long id) {
        this.receptionService.deleteCmd(id);
    }

    @Override
    public ReceptionDto creer(ReceptionDto receptionDto) {
        return this.receptionService.creer(receptionDto);
    }

    @Override
    public String modidifierCmd(ReceptionDto receptionDto) {
        return this.receptionService.modidifierCmd(receptionDto);
    }

    @Override
    public ReceptionDto obtenirId(Long id) {
        return this.receptionService.obtenirId(id);
    }
}

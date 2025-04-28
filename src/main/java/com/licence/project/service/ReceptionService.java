package com.licence.project.service;

import com.licence.project.dto.ReceptionDto;
import com.licence.project.models.Reception;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ReceptionService {
    public List<ReceptionDto> receptionList();
    public void deleteCmd(Long id);
    public ReceptionDto creer(ReceptionDto receptionDto);
    public String modidifierCmd(ReceptionDto receptionDto);

    public ReceptionDto obtenirId(Long id);

}

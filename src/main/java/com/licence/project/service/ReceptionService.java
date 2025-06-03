package com.licence.project.service;

import com.licence.project.dto.ProduitRecuDto;
import com.licence.project.dto.ReceptionDto;
import com.licence.project.models.Reception;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ReceptionService {
    List<ReceptionDto> receptionList();
    void deleteCmd(Long id);
    ReceptionDto creer(ReceptionDto receptionDto);
    ReceptionDto addProdToReception(Long idRecep, ProduitRecuDto produitRecuDto);
    String removeProdToReception(Long idRecep, Long prodId);
    ReceptionDto updateQtProdToRecep(Long idRecep, Long ProdId, Integer newQte);

    ReceptionDto obtenirId(Long id);

}

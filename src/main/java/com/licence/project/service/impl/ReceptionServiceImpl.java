package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.dto.ReceptionDto;
import com.licence.project.mapper.ReceptionMapper;
import com.licence.project.models.Reception;
import com.licence.project.repository.ReceptionRepository;
import com.licence.project.service.ReceptionService;
import com.licence.project.validator.ReceptionValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@Service
public class ReceptionServiceImpl implements ReceptionService {

    private final ReceptionRepository receptionRepository;
    private final ReceptionMapper receptionMapper;
    private ReceptionValidator receptionValidator;
    @Override
    public List<ReceptionDto> receptionList() {
        return this.receptionRepository
                .findAll().stream().map(this.receptionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteCmd(Long id) {
        if(id == null){
            log.error("Reception introuvable");
           return;
        }
        this.receptionRepository.deleteById(id);
    }

    @Override
    public ReceptionDto creer(ReceptionDto receptionDto) {

        List<String> errors = this.receptionValidator.validation(receptionDto);
        if(!errors.isEmpty()){
            log.error("Reception invalide {} ", receptionDto);
            throw new InvalidEntity("Cetter reception est invalide", ErrorCodes.INVALID_RECEPTION,errors);
        }
        return receptionMapper.toDto(receptionRepository.save(receptionMapper.toEntity(receptionDto)));
    }

    @Override
    public String modidifierCmd(ReceptionDto receptionDto) {
        if(receptionDto.getId() != null){
            receptionMapper.toDto(this.receptionRepository.save(this.receptionMapper.toEntity(receptionDto)));
        }
        return "Mise à jour effectuée avec succès";
    }

    @Override
    public ReceptionDto obtenirId(Long id) {

        if(id == null){
            log.error("Reception introuvable");
            return null;
        }
        Optional<Reception> opRecpt = this.receptionRepository.findById(id);
        ReceptionDto opReceptBD = this.receptionMapper.toDto(opRecpt.get());
        return Optional.of(opReceptBD).orElseThrow(()->
                new EntityNotFoundException("La reception dont l'id est" + id + "est introuvable", ErrorCodes.RECEPTION_NOT_FOUND));
    }
}

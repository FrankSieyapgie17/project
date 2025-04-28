package com.licence.project.service.impl;

import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.dto.RolesDto;
import com.licence.project.mapper.RolesMapper;
import com.licence.project.repository.RolesRepository;
import com.licence.project.service.RolesServcie;
import com.licence.project.validator.RolesValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Slf4j
@RequiredArgsConstructor
@Service
public class RolesServiceImpl implements RolesServcie {

    private final RolesRepository rolesRepository;
    private final RolesMapper rolesMapper;
    private final RolesValidator rolesValidator;
    @Override
    public List<RolesDto> roleList() {
        return this.rolesRepository.findAll()
                .stream().map(this.rolesMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public RolesDto creerRole(RolesDto rolesDto) {
        List<String> errors = rolesValidator.validation(rolesDto);
        if(!errors.isEmpty()){
            log.error("Chaque role requiert un libellé");
            throw new InvalidEntity("Role invlide", ErrorCodes.INVALID_ROLE, errors);
        }
        System.out.println(rolesDto);
        return rolesMapper.toDto(rolesRepository.save(rolesMapper.toEntity(rolesDto)));
    }

    @Override
    public void deleteRole(Long id) {
        if(id == null){
            log.error("Role Introuvable");
            return ;
        }
        this.rolesRepository.deleteById(id);
    }
}

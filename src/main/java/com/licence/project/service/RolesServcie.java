package com.licence.project.service;

import com.licence.project.dto.RolesDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RolesServcie {
    List<RolesDto> roleList();
    RolesDto creerRole(RolesDto rolesDto);
    void deleteRole(Long id);
    RolesDto findById(Long id);
}

package com.licence.project.controller;

import com.licence.project.controller.Api.RolesApi;
import com.licence.project.dto.RolesDto;
import com.licence.project.service.RolesServcie;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class RolesController implements RolesApi {

    private final RolesServcie rolesServcie;
    @Override
    public List<RolesDto> rolesList() {
        return this.rolesServcie.roleList();
    }

    @Override
    public RolesDto creerRole(RolesDto rolesDto) {
        return this.rolesServcie.creerRole(rolesDto);
    }

    @Override
    public void deleteRole(Long id) {
        rolesServcie.deleteRole(id);
    }

    @Override
    public RolesDto findRoleById(Long id) {
        return rolesServcie.findById(id);
    }
}

package com.licence.project.controller.Api;

import com.licence.project.dto.RolesDto;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;

@Api(APP_ROOT + "/role")
public interface RolesApi {

    @GetMapping(path = APP_ROOT + "/roles/listeRole")
    List<RolesDto> rolesList();

    @PostMapping(APP_ROOT + "/roles/creerRole")
    RolesDto creerRole(@RequestBody RolesDto rolesDto);

    @DeleteMapping(path = APP_ROOT + "/roles/deleteRole/{id}")
    void deleteRole(@PathVariable Long id);

    @GetMapping(path = APP_ROOT + "/roles/findByIdRole/{id}")
    RolesDto findRoleById(@PathVariable Long id);

}

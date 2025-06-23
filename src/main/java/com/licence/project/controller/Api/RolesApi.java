package com.licence.project.controller.Api;

import com.licence.project.dto.RolesDto;
import io.swagger.annotations.Api;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.licence.project.Utils.Constance.APP_ROOT;

@Api(APP_ROOT + "/role")

@RequestMapping(path = "roles")
public interface RolesApi {

    @GetMapping(path = "listeRole")
    List<RolesDto> rolesList();
    @PostMapping("creerRole")
    RolesDto creerRole(@RequestBody RolesDto rolesDto);
    @DeleteMapping(path = "deleteRole/{id}")
    void deleteRole(@PathVariable Long id);
    @GetMapping(path = "/findByIdRole/{id}")
    RolesDto findRoleById(@PathVariable Long id);

}

package com.licence.project.validator;

import com.licence.project.dto.RolesDto;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Component
public class RolesValidator {

    public static List<String> validation(RolesDto rolesDto){
        List<String> errors = new ArrayList<>();
        if(rolesDto == null){
            errors.add("Veuillez enregistrer le Libelle de ce role");

            return errors;
        }
        if(!StringUtils.hasLength(rolesDto.getLibelle())){
            errors.add("Veuillez enregistrer le Libelle de ce role");
        }
        return errors;
    }
}

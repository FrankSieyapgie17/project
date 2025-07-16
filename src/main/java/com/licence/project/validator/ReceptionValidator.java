package com.licence.project.validator;

import com.licence.project.dto.ReceptionDto;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class ReceptionValidator {

    public static List<String> validation(ReceptionDto receptionDto) {
        List<String> errors = new ArrayList<>();
        if(receptionDto == null) {
            errors.add("Veuillez donner une petite description");
            errors.add("Veuillez renseigner le nom du fournisseur");

            return errors;
        }
        if(!StringUtils.hasLength(receptionDto.getDescription())){
            errors.add("Veuillez donner une petite description");
        }
        if(receptionDto.getFournisseur().getId() == null) {
            errors.add("Veuillez renseigner le nom du fournisseur");
        }

        return errors;
    }
}

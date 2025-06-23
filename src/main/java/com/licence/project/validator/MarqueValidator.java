package com.licence.project.validator;

import com.licence.project.dto.MarqueDto;

import java.util.ArrayList;
import java.util.List;

public class MarqueValidator {

    public static List<String> validation(MarqueDto marqueDto) {
        List<String> errors = new ArrayList<>();
        if(marqueDto == null) {
            errors.add("Veuiller entrer le nom de cette marque !");
            return errors;
        }
        if(marqueDto.getNomMarque() == null){
            errors.add("Veuiller ntrer le nom de cette marque !");
        }

        return errors;
    }

}

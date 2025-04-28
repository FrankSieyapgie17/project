package com.licence.project.validator;

import com.licence.project.dto.CategorieDto;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Component

public class CategorieValidator {

    public static List<String> validation(CategorieDto categorieDto){
        List<String> errors = new ArrayList<>();
        if(categorieDto == null) {
            errors.add("Veuiller enregistrer le nom de cette categorie");
            errors.add("Veuillez enregistrer une descrition à cette catégorie");
            return errors;
        }
        if(categorieDto.getNomCat() == null){
            errors.add("Veuiller enregistrer le nom de cette categorie");
        }
        if(categorieDto.getDescription() == null){
            errors.add("Veuillez enregistrer une descrition à cette catégorie");
        }

        return errors;
    }


}

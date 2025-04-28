package com.licence.project.validator;

import com.licence.project.dto.StockageDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class StockageValidator {
    public static List<String> validation(StockageDto stockageDto) {
        List<String> errors = new ArrayList<>();
        if(stockageDto == null){
            errors.add("Veuillez enregistrer la quantité de produits livrés");
            return errors;
        }
        if(stockageDto.getQuantite() == null){
            errors.add("Veuillez enregistrer la quantité de produits livrés");
        }

        return errors;
    }


}

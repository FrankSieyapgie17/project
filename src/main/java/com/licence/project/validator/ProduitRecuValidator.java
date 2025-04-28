package com.licence.project.validator;

import com.licence.project.dto.ProduitRecuDto;
import com.licence.project.dto.StockageDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


@Component
public class ProduitRecuValidator {

    public static List<String> validation(ProduitRecuDto produitRecuDto) {
        List<String> errors = new ArrayList<>();
        if(produitRecuDto == null){
            errors.add("Veuillez enregistrer la quantité de produits livrés");
            return errors;
        }
        if(produitRecuDto.getQuantite() == null){
            errors.add("Veuillez enregistrer la quantité de produits livrés");
        }

        return errors;
    }
}

package com.licence.project.validator;

import com.licence.project.dto.ProduitsDto;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProduitsValidator {

    public static List<String> validation(ProduitsDto produitsDto) {
        List<String> errors = new ArrayList<>();
        if (produitsDto == null) {
            errors.add("Il est important de donner une description a chaque produit");
            errors.add("Veuillez enregistrer le prix unitaire de ce produit");
           // errors.add("Veuillez mettre la photo correspondant à ce produit");
            errors.add("Veuillez enregistrer la marque à laquelle appartient ce produit");
            errors.add("Veuillez enregistrer le nom du produit");
            errors.add("Veuillez selectionner une catégorie");

            return errors;
        }
        if (!StringUtils.hasLength(produitsDto.getNom())) {
            errors.add("Veuillez enregistrer le nom du produit");
        }
        if (!StringUtils.hasLength(produitsDto.getMarque())) {
            errors.add("Veuillez enregistrer la marque  à laquelle appartient ce produit");
        }
        //if (!StringUtils.hasLength(produitsDto.getPhoto())) {
          //  errors.add("Veuillez mettre la photo correspondant à ce produit");
        //}
        if(produitsDto.getPrixUnitaire() == null){
            errors.add("Veuillez enregistrer le prix unitaire de ce produit");
        }
        if(!StringUtils.hasLength(produitsDto.getDescription())){
            errors.add("Il est important de donner une description a chaque produit");
        }
        if(produitsDto.getQuantite() == null){
            errors.add("Veuillez entrer la quantité de produits");
        }

        if(produitsDto.getCategorieDto() == null) {
            errors.add("Veuillez selectionner une catégorie");
        }

        return errors;
    }
}

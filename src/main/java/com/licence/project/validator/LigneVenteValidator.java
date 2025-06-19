package com.licence.project.validator;

import com.licence.project.dto.LigneVenteDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


@Component
public class LigneVenteValidator {
    public List<String> validation(LigneVenteDto ligneVenteDto){

        List<String> errors = new ArrayList<>();
        if(ligneVenteDto == null){

            errors.add("Veuillez enregistrer le prix unitaire de ce produit");
            errors.add("Veuillez renseigner la quantité de produit désirée ");
            errors.add("Veuillez Renseigner le produit de cette ligne de vente");

            return errors;
        }
        if(ligneVenteDto.getQuantite() == null) {
            errors.add("Veuillez renseigner la quantité de produit désirée ");
        }

        if(ligneVenteDto.getPrixUnitaire() == null){
            errors.add("Veuillez enregistrer le prix unitaire de ce produit");
        }
        if(ligneVenteDto.getProduitsDto() == null) {
            errors.add("Veuillez Renseigner le produit de cette ligne de vente");
        }


        return errors;
    }
}

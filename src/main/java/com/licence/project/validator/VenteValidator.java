package com.licence.project.validator;

import com.licence.project.dto.VenteDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class VenteValidator {

    public List<String> validation(VenteDto venteDto){

        List<String> errors = new ArrayList<>();
        if(venteDto == null){

            errors.add("Veuillez enregistrer le prix de vente de ce produit");
            errors.add("Veuillez enregistrer le statut de cette vente");
            return errors;
        }
        if(venteDto.getPrixVente() == null){
            errors.add("Veuillez enregistrer le prix de vente de ce produit");
        }
        if(venteDto.getStatut() == null){
            errors.add("Veuillez enregistrer le statut de cette vente");
        }

        return errors;
    }
}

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
            errors.add("Veuillez renseigner la date a laquelle le produit est vendu");
            errors.add("Veuillez enregistrer le statut de cette vente");
            return errors;
        }

        if(venteDto.getDateVente() == null) {
            errors.add("Veuillez renseigner la date a laquelle le produit est vendu");
        }
        if(venteDto.getStatut() == null){
            errors.add("Veuillez enregistrer le statut de cette vente");
        }

        return errors;
    }
}

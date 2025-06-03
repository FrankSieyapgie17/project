package com.licence.project.validator;

import com.licence.project.dto.CmdClientDto;

import java.util.ArrayList;
import java.util.List;

public class CmdClientValidator {

    public static List<String> validation(CmdClientDto cmdClientDto){
        List<String> errors = new ArrayList<>();
        if(cmdClientDto == null){
            errors.add("Veuillez Senlectionner le client de cette commande");
            errors.add("Veuiller enregistrer la date de la création de cette commande");
            errors.add("Veuillez enregistrer la quantite de produits commandée");
            return errors;
        }
        if(cmdClientDto.getDate_livraison() == null) {
            errors.add("Veuiller enregistrer la date de la création de cette commande");
        }
        if(cmdClientDto.getQuantite() == null){
            errors.add("Veuillez enregistrer la quantite de produits commandée");
        }
        if(cmdClientDto.getClientDto() == null || cmdClientDto.getClientDto().getId() == null ) {
            errors.add("Veuillez Senlectionner le client de cette commande");
        }

        return errors;
    }
}

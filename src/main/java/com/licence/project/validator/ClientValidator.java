package com.licence.project.validator;

import com.licence.project.dto.ClientDto;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Component
public class ClientValidator {
    public static List<String> validation(ClientDto clientDto){
        List<String> errors = new ArrayList<>();
        if(clientDto == null){
            errors.add("Veuiller enregistrer le nom du client");
            errors.add("Veuiller enregistrer le prenom de ce client");
            errors.add("Veuiller enregistrer l'adresse mail de ce client");
            errors.add("Veuiller enregistrer l'adresse du client");
            errors.add("Veuiller enregistrer le numero de téléphone de ce client");
            errors.add("Veuiller enegistrer la ville de ce client");
            errors.add("Veuiller enregistrer le contact de ce client");

            return errors;
        }


    if(!StringUtils.hasLength(clientDto.getNom())){
        errors.add("Veuiller enregistrer le nom du client");
    }
        if(!StringUtils.hasLength(clientDto.getPrenom())){
        errors.add("Veuiller enregistrer le prenom de ce client");
    }
        if(!StringUtils.hasLength(clientDto.getEmail())){
        errors.add("Veuiller enregistrer l'adresse mail de ce client");
    }
        if(!StringUtils.hasLength(clientDto.getAdresse())){
            errors.add("Veuiller enregistrer l'adresse du client");
        }
        if(!StringUtils.hasLength(clientDto.getNumTel())){
            errors.add("Veuiller enregistrer le numero de téléphone de ce client");
        }
        if(!StringUtils.hasLength(clientDto.getVille())){
            errors.add("Veuiller enegistrer la ville de ce client");
        }
        if(!StringUtils.hasLength(clientDto.getContact())){
            errors.add("Veuiller enregistrer le contact de ce client");
        }

        return errors;
    }
}

package com.licence.project.validator;

import com.licence.project.dto.UtilisateurDto;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Component
public class UtilisateurValidator {
    public static List<String> validation(UtilisateurDto utilisateurDto) {
        List<String> errors = new ArrayList<>();
        if (utilisateurDto == null) {

            errors.add("Veuiller enregistrer le nom de l'Utilisateur");
            errors.add("Veuiller enregistrer le login de l'utilisateur");
            errors.add("Veuiller enregistrer l'adresse mail de l'utiisateur");
            errors.add("Veuiller enregistrer le mot de passe de l'utilisateur");
            return errors;
        }
        if(!StringUtils.hasLength(utilisateurDto.getNom())){
            errors.add("Veuiller enregistrer le nom de l'Utilisateur");
        }
        if(!StringUtils.hasLength(utilisateurDto.getLogin())){
            errors.add("Veuiller enregistrer le login de l'utilisateur");
        }
        if(!StringUtils.hasLength(utilisateurDto.getEmail())){
            errors.add("Veuiller enregistrer l'adresse mail de l'utiisateur");
        }
        if(!StringUtils.hasLength(utilisateurDto.getPassword())){
            errors.add("Veuiller enregistrer le mot de passe de l'utilisateur");
        }

        return errors;
    }
}

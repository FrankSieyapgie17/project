package com.licence.project.validator;

import com.licence.project.dto.ChandePasswordDto;
import com.licence.project.dto.UtilisateurDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Slf4j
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


    public List<String> changePasswordValidator(ChandePasswordDto change) {
        List<String> errors = new ArrayList<>();

        if (change == null) {
            errors.add( "Veuillez renseigner l'ancien mot de passe");
            errors.add( "Veuillez renseigner le nouveau mot de passe");
            errors.add("Veuillez renseigner la confirmation du nouveau mot de passe");
            return errors;
        }

        if (!StringUtils.hasLength(change.getOldPassword())) {
            errors.add("Veuillez renseigner l'ancien mot de passe");
        }
        if (!StringUtils.hasLength(change.getMotDePasse())) {
            errors.add("Veuillez renseigner le nouveau mot de passe");
        }
        if (!StringUtils.hasLength(change.getConfirmMdp())) {
            errors.add("Veuillez renseigner la confirmation du nouveau mot de passe");
        }
        if (!StringUtils.hasLength(change.getConfirmMdp()) && StringUtils.hasLength(change.getMotDePasse())
                && change.getConfirmMdp().equals(change.getMotDePasse())) {
            errors.add("Le nouveau mot de passe ne coincide pas avec le mot de passe de confirmation") ;
        }
        return errors;
    }
}



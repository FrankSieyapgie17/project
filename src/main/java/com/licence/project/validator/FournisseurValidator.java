package com.licence.project.validator;

import com.licence.project.dto.FournisseurDto;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Component
public class FournisseurValidator {
    public static List<String> validation(FournisseurDto fournisseurDto){
        List<String> errors = new ArrayList<>();
        if(fournisseurDto == null){
            errors.add("Veuiller enregistrer le nom du fournisseur");
            errors.add("Veuiller enregistrer le prenom de ce fournisseur");
            errors.add("Veuiller enregistrer l'adresse mail de ce fournisseur");
            errors.add("Veuiller enregistrer l'adresse de ce fournisseur");
            errors.add("Veuiller enregistrer le numero de téléphone de ce fournisseur");
            errors.add("Veuiller enegistrer la ville de ce fournisseur");
            errors.add("Veuiller enregistrer le contact de ce fournisseur");
         //   errors.add("Veuillez enregistrer le produit que ce founisseur fournit ");
            return errors;
        }

        if(!StringUtils.hasLength(fournisseurDto.getNomFour())){
            errors.add("Veuiller enregistrer le nom du fournisseur");
        }
        if(!StringUtils.hasLength(fournisseurDto.getPrenom())){
            errors.add("Veuiller enregistrer le prenom de ce fournisseur");
        }
        if(!StringUtils.hasLength(fournisseurDto.getEmail())){
            errors.add("Veuiller enregistrer l'adresse mail de ce fournisseur");
        }
            if(!StringUtils.hasLength(fournisseurDto.getAdresse())){
                errors.add("Veuiller enregistrer l'adresse de ce fournisseur");
            }
            if(!StringUtils.hasLength(fournisseurDto.getNumTel())){
                errors.add("Veuiller enregistrer le numero de téléphone de ce fournisseur");
            }
            if(!StringUtils.hasLength(fournisseurDto.getVille())){
                errors.add("Veuiller enegistrer la ville de ce fournisseur");
            }
            if(!StringUtils.hasLength(fournisseurDto.getContact())){
                errors.add("Veuiller enregistrer le contact de ce fournisseur");
            }

//            if(fournisseurDto.getIdProduit() == null){
//                errors.add("Veuillez enregistrer le produit que ce founisseur fournit ");
//            }
        return errors;
    }
}

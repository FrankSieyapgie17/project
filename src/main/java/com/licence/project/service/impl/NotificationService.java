package com.licence.project.service.impl;

import com.licence.project.models.Fournisseur;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
public class NotificationService {

    JavaMailSender javaMailSender;
    public void envoyer(Fournisseur fournisseur){
        SimpleMailMessage message = new  SimpleMailMessage();
        message.setFrom("info@skysoft.com");
        message.setTo(fournisseur.getEmail());
        message.setSubject("Notification de stock");
        String text = String.format("Bonjour %s, <br/> Le produit %s a ateint son seuil. Nous avons besoin d'une livraison",
               fournisseur.getNomFour(),
                fournisseur.getProduits().getNom());
        message.setText(text);
        this.javaMailSender.send(message);
    }
}

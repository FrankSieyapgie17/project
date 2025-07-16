package com.licence.project.RH.service;

import com.licence.project.RH.dto.EmployeDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Async
    public void sendEmployeeActivationEmail(EmployeDto activationDto) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(activationDto.getEmail());
        message.setSubject("Activation de votre compte employé");
        message.setText(buildActivationMessage(activationDto));

        mailSender.send(message);
    }

    private String buildActivationMessage(EmployeDto dto) {


        return String.format(
                "Bonjour %s %s,\n\n" +
                        "Votre compte employé a été activé avec les informations suivantes :\n\n" +
                        "Nom : %s\n" +
                        "Prénom : %s\n" +
//                        "Salaire : %.2f\n" +
//                        "Durée du contrat : %d mois\n" +
                        "Poste : %s\n" +
//                        "Type de contrat : %s\n\n" +
//                        "%s\n\n" +
                        "Cordialement,\n" +
                        "L'équipe de 2FMOTO vous souhaite la Bienvenue dans l'équipe !",
                dto.getPrenom(), dto.getNom(),
                dto.getNom(), dto.getPrenom(),
//                dto.getContrat().getSalaire(), dto.getContrat().getDureeMois(),
                dto.getRole().getLibelle() //, dto.getContrat().getTypeContrat()

        );
    }
}

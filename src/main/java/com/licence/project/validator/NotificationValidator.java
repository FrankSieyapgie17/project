package com.licence.project.validator;

import com.licence.project.dto.CmdClientDto;
import com.licence.project.dto.NotificationDto;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class NotificationValidator {

    public static List<String> validation(NotificationDto notificationDto){
        List<String> errors = new ArrayList<>();
        if(notificationDto == null){
            errors.add("Veuiller enregistrer un message");
            errors.add("Veuiller enregistrer la date de la notification");
            errors.add("Veuiller enregistrer le mail du destinataire");
            errors.add("Veuiller enregistrer le mail de celui qui recevra cette notification");

            return errors;
        }

        if(!StringUtils.hasLength(notificationDto.getMessage())){
            errors.add("Veuiller enregistrer un message");
        }
        if(notificationDto.getNotificationDate() == null) {
            errors.add("Veuiller enregistrer la date de la notification");
        }
        if(!StringUtils.hasLength(notificationDto.getSender())){
            errors.add("Veuiller enregistrer le mail du destinataire");
        }
        if(!StringUtils.hasLength(notificationDto.getRecepteur())){
            errors.add("Veuiller enregistrer le mail de celui qui recevra cette notification");
        }

        return errors;
    }
}

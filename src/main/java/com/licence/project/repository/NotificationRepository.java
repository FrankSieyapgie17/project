package com.licence.project.repository;

import com.licence.project.dto.NotificationDto;
import com.licence.project.models.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    NotificationDto findByNotificationDate(Date dateEnvoi);
    NotificationDto findNotificationByRecepteur(String recepteur);
}

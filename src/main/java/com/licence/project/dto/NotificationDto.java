package com.licence.project.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@Builder
public class NotificationDto {

    private Long id;
    private String message;
    private String sender;
    private String recepteur;
    private LocalDateTime notificationDate;
}

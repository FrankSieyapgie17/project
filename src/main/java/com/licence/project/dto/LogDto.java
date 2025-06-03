package com.licence.project.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class LogDto {
    private Long id;
    private LocalDateTime dateLog;
    private String message;
    private String action;
    private String source;
    
    private UtilisateurDto utilisateurDto;
    
}

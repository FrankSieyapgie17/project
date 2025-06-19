package com.licence.project.service;

import com.licence.project.dto.UtilisateurDto;
import org.springframework.stereotype.Service;


public interface LogService {
    void logAction(String message, String action, String source, UtilisateurDto utilisateurDto);
    void logAction(String action, String source);
}

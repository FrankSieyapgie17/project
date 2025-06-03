package com.licence.project.service;

import com.licence.project.dto.UtilisateurDto;
import org.springframework.stereotype.Service;

@Service
public interface LogService {
    public void logAction(String message, String action, String source, UtilisateurDto utilisateurDto);
    public void logAction(String action, String source);
}

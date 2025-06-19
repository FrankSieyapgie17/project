package com.licence.project.service.impl;

import com.licence.project.dto.LogDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.mapper.LogMapper;
import com.licence.project.models.Log;
import com.licence.project.repository.LogRepository;
import com.licence.project.service.LogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogServiceImpl implements LogService {

    private final LogRepository logRepository;
    private final LogMapper logMapper;

    @Override
    public void logAction(String message, String action, String source, UtilisateurDto utilisateurDto) {

        Log logent = new Log();

        logMapper.toDto(logRepository.save(logent));
    }

    @Override
    public void logAction(String action, String source) {
        Log logge = new Log();

        logMapper.toDto(logRepository.save(logge));
    }
}

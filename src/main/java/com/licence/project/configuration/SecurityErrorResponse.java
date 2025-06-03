package com.licence.project.configuration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.licence.project.handler.CodeErrors;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.text.SimpleDateFormat;

@Component
@RequiredArgsConstructor
public class SecurityErrorResponse {

    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");

    private final ObjectMapper objectMapper;

    public void sendErrorResponse(HttpServletRequest request, HttpServletResponse response, int status, String message) throws IOException {
        CodeErrors errorDetails = CodeErrors.builder()
                .message(message)
                .http(status)
                .build();

        response.setStatus(status);
        response.setContentType("application/json");
        objectMapper.setDateFormat(dateFormat);
        response.getWriter().write(objectMapper.writeValueAsString(errorDetails));
    }
}

package com.licence.project.dto.auth;

import com.licence.project.models.enumeration.TokenType;
import com.licence.project.models.Utilisateur;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@Builder
public class TokenDto {

    private Long id;
    private String value;
    private TokenType tokenType;
    private boolean revoked;
    private boolean expired;
    private Utilisateur user;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
}

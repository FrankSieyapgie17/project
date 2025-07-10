package com.licence.project.dto;


import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@ToString
public class UtilisateurDto {

    private Long id;
    private String nom;
    private String login;
    private String email;
    private String password;
    private String image;
    private String extension;
    private byte[] byteImage;
    private String tel;
    private LocalDateTime updateDate;
    private Set<RolesDto> roles;
}

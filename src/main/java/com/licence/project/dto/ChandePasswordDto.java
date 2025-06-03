package com.licence.project.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class ChandePasswordDto {

    private Long id;
    private String email;
    private String oldPassword;
    private String motDePasse;
    private String confirmMdp;
}

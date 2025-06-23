package com.licence.project.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class MarqueDto {

    private Long id;
    private String nomMarque;
    private boolean actif = false;
    private LocalDateTime dateCreation;

}


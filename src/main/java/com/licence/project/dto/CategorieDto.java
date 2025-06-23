package com.licence.project.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Builder
@Data
public class CategorieDto {

    private Long id;
    private String nomCat;
    private String description;
    private boolean status= false;
    private LocalDateTime dateCreation;
    private String agent;
}

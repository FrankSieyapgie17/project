package com.licence.project.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Builder
@Data
public class CategorieDto {

    private Long id;
    private String nomCat;
    private String description;
    private Instant dateCreation;
    private ProduitsDto produitsDto;
}

package com.licence.project.dto;

import com.licence.project.models.SourceStock;
import com.licence.project.models.TypeStock;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDateTime;

@Data
@Builder
public class StockageDto {
    private Long id;
    private Integer quantite;
    private LocalDateTime lastStockageDate;
    private TypeStock typeStock;
    private SourceStock sourceStock;

    private ReceptionDto receptionDto;
    private ProduitsDto produitsDto;
}

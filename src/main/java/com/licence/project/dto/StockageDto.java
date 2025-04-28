package com.licence.project.dto;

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

    private ReceptionDto receptionDto;
    private ProduitsDto produitsDto;
}

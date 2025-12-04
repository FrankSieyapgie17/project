package com.licence.project.dto;

import com.licence.project.models.enumeration.SourceStock;
import com.licence.project.models.enumeration.TypeStock;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockageDto {
    private Long id;
    private Integer quantite;
    private LocalDateTime lastStockageDate;
    private TypeStock typeStock;
    private SourceStock sourceStock;
    private ReceptionDto reception;
    private VenteDto vente;
    private ProduitsDto produits;
}

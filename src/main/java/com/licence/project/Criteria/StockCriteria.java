package com.licence.project.Criteria;


import com.licence.project.models.enumeration.SourceStock;
import com.licence.project.models.enumeration.TypeStock;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Builder
@Data
@NoArgsConstructor
public class StockCriteria {

    private Long idProd;
    private TypeStock type;
    private SourceStock source;
    private Integer quantite;
    private String typeClassement;
    private Boolean classement;
    private Integer limite;

}

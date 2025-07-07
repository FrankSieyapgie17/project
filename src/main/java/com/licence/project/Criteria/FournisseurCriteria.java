package com.licence.project.Criteria;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FournisseurCriteria {

    private String nomFour;
    private Boolean actif;
    private String email;
    private Integer limite;
    private Boolean classement;
    private String typeClassement;
    private Long idProd;
    private String numTel;
}

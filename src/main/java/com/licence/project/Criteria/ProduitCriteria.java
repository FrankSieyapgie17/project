package com.licence.project.Criteria;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class ProduitCriteria {

    private String nom;
    private String code;
    private Long idMarque;
    private Boolean actif;
    private Integer limite;
    private Long idCat;
    private Boolean classement;
    private String typeClassement;
}

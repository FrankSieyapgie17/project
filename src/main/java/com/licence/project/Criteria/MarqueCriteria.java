package com.licence.project.Criteria;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class MarqueCriteria {

    private String nomMarque;
    private Boolean actif;
    private Integer limite;
    private Boolean classement;
    private String typeClassement;
}

package com.licence.project.Criteria;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientCriteria {

    private String email;
    private Integer limite;
    private String nom;
    private Boolean classement;
    private String typeClassement;
    private String numTel;
}

package com.licence.project.Criteria;

import com.licence.project.models.enumeration.StatutVente;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VenteCriteria {
    @Override
    public String toString() {
        return "VenteCriteria{" +
                "statut=" + statut +
                ", idClient=" + idClient +
                ", idProd=" + idProd +
                ", dateVente=" + dateVente +
                ", limite=" + limite +
                ", classement=" + classement +
                ", typeClassement='" + typeClassement + '\'' +
                ", totalVente=" + totalVente +
                '}';
    }

    private StatutVente statut;
    private Long idClient;
    private Long idProd;
    private LocalDate dateVente;
    private Integer limite;
    private Boolean classement;
    private String typeClassement;
    private Integer totalVente;
}

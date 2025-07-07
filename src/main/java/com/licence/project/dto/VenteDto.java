package com.licence.project.dto;

import com.licence.project.models.enumeration.StatutVente;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.Set;

@Data
@Builder
@ToString
public class VenteDto {

    private Long id;
    private StatutVente statut;
    private LocalDateTime dateVente;
    private Integer totalVente;
    private Set<LigneVenteDto> ligneVentes;
    private ClientDto client;

    public boolean isProduitVendu() {
        return StatutVente.VENDU.equals(this.statut);
    }

}

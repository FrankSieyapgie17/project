package com.licence.project.dto;

import com.licence.project.models.StatusCmd;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Builder
@Data

public class CmdClientDto {
    private Long id;
    private Instant date_livraison;
    private Integer quantite;
    private StatusCmd statusCmd;
    private ProduitsDto produitsDto;
    private ClientDto clientDto;

}


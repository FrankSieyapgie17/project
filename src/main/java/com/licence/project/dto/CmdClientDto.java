package com.licence.project.dto;

import com.licence.project.models.StatusCmd;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;

@Builder
@Data

public class CmdClientDto {
    private Long id;
    private LocalDateTime date_cmd;
    private LocalDateTime date_livraison;
    private BigDecimal quantite;
    private StatusCmd statusCmd;
    private ProduitsDto produitsDto;
    private ClientDto clientDto;

    public boolean commandeLivree() {
        return StatusCmd.LIVREE.equals(this.statusCmd);
    }

}


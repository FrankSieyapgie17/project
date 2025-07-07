package com.licence.project.Criteria;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReceptionCriteria {

    private String fournisseur;
    private LocalDateTime dateReception;
    private Integer limite;
}

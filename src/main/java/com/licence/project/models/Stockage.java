package com.licence.project.models;

import com.licence.project.models.enumeration.SourceStock;
import com.licence.project.models.enumeration.TypeStock;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class )
@NoArgsConstructor
@Entity
@Table(name = "stockage")
public class Stockage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "stockageId")
    private Long id;
    @Column(name = "quantite", nullable = false)
    private Integer quantite;

    @LastModifiedDate
    @Column(name = "last_stockage_date")
    private LocalDateTime lastStockageDate;

    @Column(name = "type_stock")
    private TypeStock typeStock;

    @Column(name = "source_stock")
    private SourceStock sourceStock;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reception_id")
    private Reception reception;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vente_id")
    private Vente vente;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "produits_id")
    private Produits produits;
}

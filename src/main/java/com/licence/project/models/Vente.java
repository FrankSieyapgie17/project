package com.licence.project.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Data
@Entity
@Table(name = "vente")
public class Vente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "venteId")
    private Long id;
    @NotEmpty
    @Column(name = "prix_achat")
    private Integer prixAchat;
    @NotEmpty
    @Column(name = "prix_vente")
    private Integer prixVente;

    @Column(name = "Qte_Cmdée")
    private Integer quantite;
    @LastModifiedDate
    @Column(name = "date_vente")
    private LocalDateTime dateVente;
    @NotEmpty
    @Column(name = "statut")
    private StatutVente statut;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "produit_id")
    private Produits produits;

}

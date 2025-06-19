package com.licence.project.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
@Data
@Entity
@Table(name = "produit")
public class Produits {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "produits_id")
    private Long id;

    @Column(name = "nom_produit", nullable = false)
    private String nom;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "description")
    private String description;

    @Column(name = "marque")
    private String marque;

    @CreatedDate
    @Column(name = "date_creation")
    private LocalDateTime dateCreation;

    @LastModifiedDate
    @Column(name = "last_modification")
    private LocalDateTime dateDernierMod;

    @Column(name = "prix_achat", nullable = false)
    private int prixAchat;

    @Column(name = "prix_unitaire", nullable = false)
    private Integer prixUnitaire;

    @Column(name = "photo")
    private String photo;

    @Column(name = "Seuil_stock")
    private Integer quantite;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "categorie_id")
    private  Categorie categorie;



    @PostPersist
    @PostUpdate
    @PrePersist
    @PreUpdate
    void p() {
        code = "INV_AB_" + id;
    }

}

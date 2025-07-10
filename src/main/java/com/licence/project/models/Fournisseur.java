package com.licence.project.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EntityListeners(AuditingEntityListener.class)
@Entity
@Table(name = "fournisseur")

public class Fournisseur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "fournisseurId")
    private Long id;
    @Column(name = "nom_fournisseur")
    private String nomFour;
    @Column(name = "prenom")
    private String prenom;
    @Email
    @Column(name = "email", unique = true)
    private String email;
    @Column(name = "statut")
    private boolean actif = true;
    @Column(name = "montant")
    private int montant;
    @Column(name = "adresse", nullable = false)
    private String adresse;
    @Column(name = "Téléphone")
    private String numTel;
    @Column(name = "ville", nullable = false)
    private String ville;
    @Column(name = "contact", nullable = false)
    private String contact;
    @CreatedDate
    @Column(name = "creation_date", nullable = false, updatable = false)
    private LocalDateTime dateCreation;
    @LastModifiedDate
    @Column(name = "last_modification")
    private LocalDateTime dateDerniereMod;



//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "produits_id")
//    private Produits produits;


}

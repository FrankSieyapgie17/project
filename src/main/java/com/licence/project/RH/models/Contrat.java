package com.licence.project.RH.models;


import com.licence.project.RH.enumeration.StatutContrat;
import com.licence.project.RH.enumeration.TypeContrat;
import com.licence.project.models.Roles;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@AllArgsConstructor
@Entity
@Table(name = "contrat")
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contrat_id")
    private Long id;

    @Column(name = "numero_contrat", unique = true, nullable = false)
    private String numeroContrat;

    @Column(name = "salaire", nullable = false, precision = 10, scale = 2)
    private BigDecimal salaire;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin", nullable = false)
    private LocalDate dateFin;

    @Column(name = "duree_mois", nullable = false)
    private Integer dureeMois;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_contrat", nullable = false)
    private TypeContrat typeContrat;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut_contrat", nullable = false)
    private StatutContrat statutContrat = StatutContrat.EN_ATTENTE;

    @Column(name = "description")
    private String description;

    @Column(name = "renouvele_depuis_contrat_id")
    private Long renouvelleDepuisContratId;

    @CreatedDate
    @Column(name = "date_creation")
    private LocalDateTime dateCreation;

    @LastModifiedDate
    @Column(name = "date_modification")
    private LocalDateTime dateModification;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;
}

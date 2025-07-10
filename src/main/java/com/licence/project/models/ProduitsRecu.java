package com.licence.project.models;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EntityListeners(AuditingEntityListener.class)
@Entity
@Table(name = "produits_recu")
public class ProduitsRecu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    @CreatedDate
    @Column(name = "date_creation", nullable = false)
    private LocalDateTime dateRecep;
    @Column(name = "QteReçu", nullable = false)
    private Integer quantite;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produits_id", referencedColumnName = "produits_id")
    private Produits produits;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reception_id")
    @JsonBackReference // pour eviter les boucles tacksowerflow
    private Reception reception;


}

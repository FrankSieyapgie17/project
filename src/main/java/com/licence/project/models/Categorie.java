package com.licence.project.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Entity
@Table(name = "categorie")
public class Categorie {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "categorieId")
    private Long id;
    @Column(name = "nomCategorie")
    private String nomCat;
    @Column(name = "descriptiton")
    private String description;
    @CreatedDate
    @Column(name = "date_creation", nullable = false, updatable = false)
    private LocalDateTime dateCreation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produits_id", referencedColumnName = "produitsId")
    private  Produits produits;
}

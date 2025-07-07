package com.licence.project.models;

import com.licence.project.models.enumeration.StatutVente;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.Set;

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

    @Column(name = "total")
    private Integer totalVente;

    @CreatedDate
    @Column(name = "date_vente")
    private LocalDateTime dateVente;

    @Column(name = "statut")
    @Enumerated(EnumType.STRING)
    private StatutVente statut;

    @OneToMany(mappedBy = "vente",cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Set<LigneVente> ligneVentes;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "client_id")
    private Client client;
}

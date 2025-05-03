package com.licence.project.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@EntityListeners(AuditingEntityListener.class)
@Data
@Entity
@Table(name = "cmd_client")
public class CmdClient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    @Column(name = "date_commande", nullable = false)
    @CreatedDate
    private LocalDateTime date_cmd;
    @Column(name = "date_livraison", nullable = false)
    @LastModifiedDate
    private LocalDateTime date_livraison;
    @Column(name = "Qt_commande")
    private BigDecimal quantite;
    @Column(name = "Status")
    private StatusCmd statusCmd;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", referencedColumnName = "clientId")
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produits_id", referencedColumnName = "produitsId")
    private Produits produits;
}

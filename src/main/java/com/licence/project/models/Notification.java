package com.licence.project.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@EntityListeners(AuditingEntityListener.class)
@Entity
@Table(name = "notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    @Column(name = "message",nullable = false)
    private String message;
    @Column(name = "destinataire")
    private String sender;
    @Column(name = "destinateur")
    private String recepteur;
    @Column(name = "date", nullable = false)
    private LocalDateTime notificationDate;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
}

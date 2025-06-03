package com.licence.project.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;

@Entity
@Table(name = "Loggeur")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Log {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    @CreatedDate
    @Column(name = "date_log", nullable = false)
    private LocalDateTime dateLog;

    @Column(name = "message")
    private String message;

    @Column(name = "action")
    private String action;

    @Column(name = "source")
    private String source;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur utilisateur;

    @PrePersist
    public void persit() {
        dateLog = LocalDateTime.now();
    }

}

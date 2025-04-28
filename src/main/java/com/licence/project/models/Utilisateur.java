package com.licence.project.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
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
@Table(name = "utilisateur")
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "utilisateurId")
    private Long id;
    @Column(name = "nom")
    private String nom;
    @Column(name = "login")
    private String login;
    @Email
    @Column(name = "email", unique = true)
    private String email;
    @Column(name = "password")
    private String password;
    @CreatedDate
    @Column(name = "date")
    private LocalDateTime dateCreationUtil;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "roles_utilisateur",
            joinColumns = {
                    @JoinColumn(name = "utilisateur_id", referencedColumnName = "utilisateurId"),
            },
            inverseJoinColumns = @JoinColumn(name = "role_id", referencedColumnName = "rolesId")
    )
    private Set<Roles> roles;
}

package com.licence.project.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Data
@Entity
@ToString
@Table(name = "utilisateur")
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "utilisateurId")
    private Long id;

    @Column(name = "nom")
    private String nom;

    @Column(name = "login", nullable = false, length = 50)
    private String login;

    @Email
    @Column(name = "email", unique = true, nullable = false, length = 50)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "téléphone")
    private String tel;

    @Column(name = "image", nullable = false)
    private String image;

    @CreatedDate
    @Column(name = "create_date")
    private LocalDateTime dateCreationUtil;

    @LastModifiedDate
    @Column(name = "date_date")
    private LocalDateTime updateDate;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "roles_utilisateur",
            joinColumns = {
                    @JoinColumn(name = "utilisateur_id"),
            },
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Roles> roles;

    @Override
    public String toString() {
        return "Roles{" +
                "id=" + id +
                ", utilisateurs=" + password +  // ← appel toString() sur Utilisateur
                '}';
    }
}

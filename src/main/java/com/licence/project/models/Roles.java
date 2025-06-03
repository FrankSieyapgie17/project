package com.licence.project.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "roles")
public class Roles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "rolesId")
    private Long id;
    @Column(name = "libelle", unique = true)
    private String libelle;

    @ManyToMany(mappedBy = "roles")
    private Set<Utilisateur> utilisateurs;
}

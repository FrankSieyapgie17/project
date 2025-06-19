package com.licence.project.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Objects;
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

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final Roles entity = (Roles) o;
        return Objects.equals(id, entity.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Roles{" +
                "id=" + id +
                ", utilisateurs=" + libelle +  // ← appel toString() sur Utilisateur
                '}';
    }
}

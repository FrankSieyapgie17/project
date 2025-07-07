package com.licence.project.specification;


import com.licence.project.Criteria.FournisseurCriteria;
import com.licence.project.models.Fournisseur;
import com.licence.project.models.Produits;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

import java.beans.Transient;
import java.util.Objects;

@NoArgsConstructor
public class FournisseurSpecification {

    @Transient
    private static Specification<Fournisseur> withName(String nomFour) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("nomFour"), "%".concat(nomFour).concat("%"));
    }
    @Transient
    private static Specification<Fournisseur> withEmail(String email) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("email"), "%".concat(email).concat("%"));
    }

    @Transient
    private static Specification<Fournisseur> withNomProduit(Long idProd) {
        return (root, query, criteriaBuilder) -> {
            if (idProd == null) {
                return criteriaBuilder.conjunction();
            }
            Join<Fournisseur, Produits> prodJoin = root.join("produits", JoinType.INNER);
            return criteriaBuilder.equal(prodJoin.get("id"), idProd);
        };
    }


    @Transient
    private static Specification<Fournisseur> withPhoneNumber(String numTel) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("numTel"), "%".concat(numTel).concat("%"));
    }
    @Transient
    private static Specification<Fournisseur> withStatut(Boolean actif) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("actif"), actif);
    }

    @Transient
    private static Specification<Fournisseur> orderByDesc() {
        return (root, criteriaQuery, criteriaBuilder) -> criteriaQuery.orderBy(criteriaBuilder.desc(root.get("id"))).getRestriction();
    }
    @Transient
    private static Specification<Fournisseur> orderByAsc() {
        return (root, criteriaQuery, criteriaBuilder) -> criteriaQuery.orderBy(criteriaBuilder.asc(root.get("id"))).getRestriction();
    }

    public static Specification<Fournisseur> getSpecification(FournisseurCriteria criteria) {
        Specification<Fournisseur> specification = (root, query, criteriaBuilder) -> null;


        if (criteria.getNomFour() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(FournisseurSpecification.withName(criteria.getNomFour()));
        }
        if (criteria.getNumTel() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(FournisseurSpecification.withPhoneNumber(criteria.getNumTel()));
        }
        if (criteria.getIdProd() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(FournisseurSpecification.withNomProduit(criteria.getIdProd()));
        }
        if (criteria.getEmail() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(FournisseurSpecification.withEmail(criteria.getEmail()));
        }
        if (criteria.getActif() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(FournisseurSpecification.withStatut(criteria.getActif()));
        }
        if (criteria.getClassement() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(orderByDesc());
        }
        if (criteria.getClassement() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(orderByAsc());
        }

        return specification;
    }
}

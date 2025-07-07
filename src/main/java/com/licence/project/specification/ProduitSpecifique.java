package com.licence.project.specification;

import com.licence.project.Criteria.ProduitCriteria;
import com.licence.project.models.Categorie;
import com.licence.project.models.Marque;
import com.licence.project.models.Produits;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

import java.beans.Transient;
import java.util.Objects;

public class ProduitSpecifique {

    @Transient
    private static Specification<Produits> withName(String nom) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("nom"), "%".concat(nom).concat("%"));
    }

    @Transient
    private static Specification<Produits> withCode(String code) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("code"), "%".concat(code).concat("%"));
    }

    @Transient
    private static Specification<Produits> withMarque(Long idMarque) {
        return (root, query, criteriaBuilder) -> {
            if (idMarque == null) {
                return criteriaBuilder.conjunction();
            }
            Join<Produits, Marque> marqJoin = root.join("marque", JoinType.INNER);
            return criteriaBuilder.equal(marqJoin.get("id"), idMarque);
        };
    }

    @Transient
    private static Specification<Produits> withCategorie(Long idCat) {
        return (root, query, criteriaBuilder) -> {
            if (idCat == null) {
                return criteriaBuilder.conjunction(); // Retourne toujours true
            }
            Join<Produits, Categorie> join = root.join("categorie");
            return criteriaBuilder.equal(join.get("id"), idCat);
        };
    }


    @Transient
    private static Specification<Produits> withStatus(Boolean actif) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("actif") ,actif);
    }
    @Transient
    private static Specification<Produits> orderByDesc() {
        return (root, criteriaQuery, criteriaBuilder) -> criteriaQuery.orderBy(criteriaBuilder.desc(root.get("id"))).getRestriction();
    }
    @Transient
    private static Specification<Produits> orderByAsc() {
        return (root, criteriaQuery, criteriaBuilder) -> criteriaQuery.orderBy(criteriaBuilder.asc(root.get("id"))).getRestriction();
    }


    public static Specification<Produits> getSpecification(ProduitCriteria criteria) {
        Specification<Produits> specification = (root, query, criteriaBuilder) -> null;


        if (criteria.getNom() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(ProduitSpecifique.withName(criteria.getNom()));
        }
        if (criteria.getCode() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(ProduitSpecifique.withCode(criteria.getCode()));
        }
        if (criteria.getIdCat() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(ProduitSpecifique.withCategorie(criteria.getIdCat()));
        }
        if (criteria.getIdMarque() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(ProduitSpecifique.withMarque(criteria.getIdMarque()));
        }
        if (criteria.getActif() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(ProduitSpecifique.withStatus(criteria.getActif()));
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

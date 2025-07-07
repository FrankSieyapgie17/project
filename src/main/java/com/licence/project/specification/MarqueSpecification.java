package com.licence.project.specification;

import com.licence.project.Criteria.MarqueCriteria;
import com.licence.project.models.Marque;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

import java.beans.Transient;
import java.util.Objects;

@NoArgsConstructor
public class MarqueSpecification {

    @Transient
    private static Specification<Marque> withName(String nomMarque) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("nomMarque"), "%".concat(nomMarque).concat("%"));
    }

    @Transient
    private static Specification<Marque> withStatus(Boolean actif) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.equal(root.get("actif") ,actif);
    }
    @Transient
    private static Specification<Marque> orderByDesc() {
        return (root, criteriaQuery, criteriaBuilder) -> criteriaQuery.orderBy(criteriaBuilder.desc(root.get("id"))).getRestriction();
    }
    @Transient
    private static Specification<Marque> orderByAsc() {
        return (root, criteriaQuery, criteriaBuilder) -> criteriaQuery.orderBy(criteriaBuilder.asc(root.get("id"))).getRestriction();
    }

    public static Specification<Marque> getSpecification(MarqueCriteria criteria) {
        Specification<Marque> specification = (root, query, criteriaBuilder) -> null;


        if (criteria.getNomMarque() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(MarqueSpecification.withName(criteria.getNomMarque()));
        }
        if (criteria.getActif() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(MarqueSpecification.withStatus(criteria.getActif()));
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

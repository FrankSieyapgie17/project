package com.licence.project.specification;

import com.licence.project.Criteria.StockCriteria;
import com.licence.project.models.Produits;
import com.licence.project.models.Stockage;
import com.licence.project.models.enumeration.SourceStock;
import com.licence.project.models.enumeration.TypeStock;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

import java.beans.Transient;
import java.util.Objects;

@NoArgsConstructor
public class StockSpecification {

    @Transient
    private static Specification<Stockage> withQuantite(Integer quantite) {
        return (root, query, criteriaBuilder) -> {
          return criteriaBuilder.equal(root.get("id"), quantite);
        };
    }
    @Transient
    private static Specification<Stockage> withTypeStock(TypeStock type) {
        return (root, query, criteriaBuilder) -> {
          return   criteriaBuilder.equal(root.get("typeStock"), type);
    };
    }

    @Transient
    private static Specification<Stockage> withSource(SourceStock source) {
        return (root, query, criteriaBuilder) -> {
            return criteriaBuilder.equal(root.get("sourceStock"), source);
        };
    }

    @Transient
    private static Specification<Stockage> withNomProduit(Long idProd) {
        return (root, query, criteriaBuilder) -> {
            if (idProd == null) {
                return criteriaBuilder.conjunction();
            }
            Join<Stockage, Produits> prodJoin = root.join("produits", JoinType.INNER);
            return criteriaBuilder.equal(prodJoin.get("id"), idProd);
        };
    }


    @Transient
    private static Specification<Stockage> orderByDesc() {
        return (root, criteriaQuery, criteriaBuilder) -> criteriaQuery.orderBy(criteriaBuilder.desc(root.get("id"))).getRestriction();
    }
    @Transient
    private static Specification<Stockage> orderByAsc() {
        return (root, criteriaQuery, criteriaBuilder) -> criteriaQuery.orderBy(criteriaBuilder.asc(root.get("id"))).getRestriction();
    }

    public static Specification<Stockage> getSpecification(StockCriteria criteria) {
        Specification<Stockage> specification = (root, query, criteriaBuilder) -> null;


        if (criteria.getQuantite() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(StockSpecification.withQuantite(criteria.getQuantite()));
        }
        if (criteria.getIdProd() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(StockSpecification.withNomProduit(criteria.getIdProd()));
        }
        if (criteria.getType() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(StockSpecification.withTypeStock(criteria.getType()));
        }
        if (criteria.getSource() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(StockSpecification.withSource(criteria.getSource()));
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

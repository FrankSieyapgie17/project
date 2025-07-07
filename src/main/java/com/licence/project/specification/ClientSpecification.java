package com.licence.project.specification;

import com.licence.project.Criteria.ClientCriteria;
import com.licence.project.models.Client;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

import java.beans.Transient;
import java.util.Objects;

@NoArgsConstructor
public class ClientSpecification {

        @Transient
        private static Specification<Client> withName(String nom) {
            return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("nom"), "%".concat(nom).concat("%"));
        }
        @Transient
        private static Specification<Client> withEmail(String email) {
            return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("email"), "%".concat(email).concat("%"));
        }


    @Transient
    private static Specification<Client> withPhoneNumber(String numTel) {
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("numTel"), "%".concat(numTel).concat("%"));
    }
    @Transient
    private static Specification<Client> orderByDesc() {
        return (root, criteriaQuery, criteriaBuilder) -> criteriaQuery.orderBy(criteriaBuilder.desc(root.get("id"))).getRestriction();
    }
    @Transient
    private static Specification<Client> orderByAsc() {
        return (root, criteriaQuery, criteriaBuilder) -> criteriaQuery.orderBy(criteriaBuilder.asc(root.get("id"))).getRestriction();
    }

    public static Specification<Client> getSpecification(ClientCriteria criteria) {
        Specification<Client> specification = (root, query, criteriaBuilder) -> null;


        if (criteria.getNom() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(ClientSpecification.withName(criteria.getNom()));
        }
        if (criteria.getNumTel() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(ClientSpecification.withPhoneNumber(criteria.getNumTel()));
        }
        if (criteria.getEmail() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(ClientSpecification.withEmail(criteria.getEmail()));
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

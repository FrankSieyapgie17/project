package com.licence.project.specification;


import com.licence.project.Criteria.VenteCriteria;
import com.licence.project.models.Client;
import com.licence.project.models.LigneVente;
import com.licence.project.models.Produits;
import com.licence.project.models.Vente;
import com.licence.project.models.enumeration.StatutVente;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;

import java.beans.Transient;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class VenteSpecification {

    @Transient
    private static Specification<Vente> withClient(Long idClient) {
        return (root, query, criteriaBuilder) -> {
           Join<Vente, Client> clientJoin = root.join("client");
            return criteriaBuilder.equal(clientJoin.get("id"), idClient);
        };
    }

    @Transient
    private static Specification<Vente> withProduits(Long idProd) {
        return (root, query, criteriaBuilder) -> {
            Join<Vente, LigneVente> ligneJoin = root.join("ligneVentes");
            Join<LigneVente, Produits> produitJoin = ligneJoin.join("produits");
            return criteriaBuilder.equal(produitJoin.get("id"), idProd);
        };
    }


    @Transient
    private static Specification<Vente> withDateVente(LocalDate dateVente) {
        return (root, query, criteriaBuilder) -> {
            LocalDateTime startOfDay = dateVente.atStartOfDay();
            LocalDateTime endOfDay = dateVente.atTime(LocalTime.MAX);
            return criteriaBuilder.between(root.get("dateVente"), startOfDay, endOfDay);
        };
    }

    @Transient
    private static Specification<Vente> withPrice(Integer totalVente) {
        return (root, query, criteriaBuilder) -> {return criteriaBuilder.equal(root.get("totalVente"), totalVente);
        };
    }

    @Transient
    private static Specification<Vente> withStatus(StatutVente statut) {
        return (root, query, criteriaBuilder) -> {
            return criteriaBuilder.equal(root.get("statut"), statut);
        };
    }
    @Transient
    private static Specification<Vente> orderByDesc() {
        return (root, criteriaQuery, criteriaBuilder) -> criteriaQuery.orderBy(criteriaBuilder.desc(root.get("id"))).getRestriction();
    }
    @Transient
    private static Specification<Vente> orderByAsc() {
        return (root, criteriaQuery, criteriaBuilder) -> criteriaQuery.orderBy(criteriaBuilder.asc(root.get("id"))).getRestriction();
    }


    public static Specification<Vente> getSpecification(VenteCriteria criteria) {
        Specification<Vente> specification = (root, query, criteriaBuilder) -> null;

        System.out.println("Affiche le criteria "+ criteria.toString());
        if (criteria.getIdClient() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(VenteSpecification.withClient(criteria.getIdClient()));
        }
//        if (criteria.getIdProd() != null) {
//            specification = Objects.requireNonNull(Specification.where(specification)).and(VenteSpecification.withProduits(criteria.getIdProd()));
//        }
        if (criteria.getDateVente() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(VenteSpecification.withDateVente(criteria.getDateVente()));
        }
        if (criteria.getTotalVente() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(VenteSpecification.withPrice(criteria.getTotalVente()));
        }
        if (criteria.getStatut() != null) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(VenteSpecification.withStatus(criteria.getStatut()));
        }
        if (criteria.getClassement()) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(orderByDesc());
        }
        if (!criteria.getClassement()) {
            specification = Objects.requireNonNull(Specification.where(specification)).and(orderByAsc());
        }

        return specification;
    }
}

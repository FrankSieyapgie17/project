package com.licence.project.repository;

import com.licence.project.models.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long>, JpaSpecificationExecutor<Client> {
        Optional<Client> findClientByNom(String nom);
        Optional<Client> findClientByEmail(String email);
}

package com.licence.project.repository;

import com.licence.project.models.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {
        Optional<Client> findClientByNom(String nom);
        Optional<Client> findClientByEmail(String email);

}

package com.Falcorp.Microservicee.CoreIdentity.repository;

import com.Falcorp.Microservicee.CoreIdentity.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {

    // Find by company name
    Optional<Client> findByCompanyName(String companyName);

    // Find by email
    Optional<Client> findByEmail(String email);
}

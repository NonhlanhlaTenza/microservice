package com.Falcorp.Microservicee.CoreIdentity.repository;

import com.Falcorp.Microservicee.CoreIdentity.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    // Find by employeeId
    Optional<User> findByEmployeeId(String employeeId);

    // Find by email
    Optional<User> findByEmail(String email);
}

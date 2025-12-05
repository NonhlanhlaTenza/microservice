package com.Falcorp.Microservicee.Projects_Labels.repository;

import com.Falcorp.Microservicee.Projects_Labels.model.ProjectLabel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProjectLabelRepository extends JpaRepository<ProjectLabel, UUID> {

    // Optional custom queries:

    // Find label by name (optional)
    Optional<ProjectLabel> findByName(String name);

    // Check if label name exists
    boolean existsByName(String name);
}

package com.Falcorp.Microservicee.Projects_Labels.repository;

import com.Falcorp.Microservicee.Projects_Labels.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProjectRepository extends JpaRepository<Project, UUID> {
}



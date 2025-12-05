package com.Falcorp.Microservicee.Projects_Labels.service;

import com.Falcorp.Microservicee.Projects_Labels.model.Project;

import java.util.List;
import java.util.UUID;

public interface ProjectService {

    Project createProject(Project project);

    Project updateProject(UUID projectId, Project project);

    Project getProjectById(UUID projectId);

    List<Project> getAllProjects();

    void deleteProject(UUID projectId);

    Project assignLabels(UUID projectId, List<UUID> labelIds);

}

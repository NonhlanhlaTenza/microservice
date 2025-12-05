package com.Falcorp.Microservicee.Projects_Labels.controller;

import com.Falcorp.Microservicee.Projects_Labels.dto.ProjectCreateRequestDto;
import com.Falcorp.Microservicee.Projects_Labels.dto.ProjectUpdateRequestDto;
import com.Falcorp.Microservicee.Projects_Labels.dto.ProjectResponseDto;
import com.Falcorp.Microservicee.Projects_Labels.model.Project;
import com.Falcorp.Microservicee.Projects_Labels.service.ProjectService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // CREATE PROJECT
    @PostMapping
    public ResponseEntity<Object> createProject(@RequestBody ProjectCreateRequestDto request) {

        Project project = new Project();
        project.setName(request.getName());
        project.setDescription(request.getDescription());
        project.setBillingType(request.getBillingType());
        project.setWorkspace(request.getWorkspace());
        project.setAssignedTo(request.getAssignedTo());

        Project saved = projectService.createProject(project);

        return ResponseEntity.ok(ProjectResponseDto.fromEntity(saved));
    }

    // UPDATE PROJECT
    @PutMapping("/{projectId}")
    public ResponseEntity<Object> updateProject(
            @PathVariable UUID projectId,
            @RequestBody ProjectUpdateRequestDto request
    ) {
        Project project = new Project();
        project.setName(request.getName());
        project.setDescription(request.getDescription());
        project.setBillingType(request.getBillingType());
        project.setAssignedTo(request.getAssignedTo());

        Project updated = projectService.updateProject(projectId, project);
        return ResponseEntity.ok(ProjectResponseDto.fromEntity(updated));
    }

    // GET PROJECT BY ID
    @GetMapping("/{projectId}")
    public ResponseEntity<Object> getProjectById(@PathVariable UUID projectId) {
        Project project = projectService.getProjectById(projectId);
        return ResponseEntity.ok(ProjectResponseDto.fromEntity(project));
    }

    // GET ALL PROJECTS
    @GetMapping
    public ResponseEntity<List<Object>> getAllProjects() {
        List<Object> response = projectService.getAllProjects()
                .stream()
                .map(ProjectResponseDto::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // DELETE PROJECT
    @DeleteMapping("/{projectId}")
    public ResponseEntity<Void> deleteProject(@PathVariable UUID projectId) {
        projectService.deleteProject(projectId);
        return ResponseEntity.noContent().build();
    }

    // ASSIGN LABELS TO PROJECT
    @PostMapping("/{projectId}/labels")
    public ResponseEntity<Object> assignLabels(
            @PathVariable UUID projectId,
            @RequestBody List<UUID> labelIds
    ) {
        Project project = projectService.assignLabels(projectId, labelIds);
        return ResponseEntity.ok(ProjectResponseDto.fromEntity(project));
    }
}

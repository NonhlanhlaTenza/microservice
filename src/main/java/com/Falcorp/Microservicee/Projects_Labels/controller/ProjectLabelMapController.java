/* package com.Falcorp.Microservices.Projects_Labels.controller;


import com.Falcorp.Microservices.Projects_Labels.dto.ProjectLabelMapDto;
import com.Falcorp.Microservices.Projects_Labels.service.ProjectLabelMapService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/project-label-maps")
@RequiredArgsConstructor
public class ProjectLabelMapController {

    private final ProjectLabelMapService service;

    @PostMapping
    public ResponseEntity<ProjectLabelMapDto> create(@Valid @RequestBody ProjectLabelMapDto dto) {
        ProjectLabelMapDto created = service.create(dto);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<Object> listByProject(@PathVariable String projectId) {
        return ResponseEntity.ok(service.listByProject(projectId));
    }

    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestParam String projectId, @RequestParam String labelId) {
        service.delete(projectId, labelId);
        return ResponseEntity.noContent().build();
    }
}

 */
package com.Falcorp.Microservicee.Projects_Labels.controller;

import com.Falcorp.Microservicee.Projects_Labels.dto.ProjectLabelCreateRequestDto;
import com.Falcorp.Microservicee.Projects_Labels.dto.ProjectLabelUpdateRequestDto;
import com.Falcorp.Microservicee.Projects_Labels.dto.ProjectLabelResponseDto;
import com.Falcorp.Microservicee.Projects_Labels.service.ProjectLabelService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/project-labels")
@RequiredArgsConstructor
public class ProjectLabelController {

    private final ProjectLabelService projectLabelService;

    // Create
    @PostMapping
    public ResponseEntity<ProjectLabelResponseDto> createLabel(
            @RequestBody ProjectLabelCreateRequestDto requestDto) {

        ProjectLabelResponseDto response = projectLabelService.createLabel(requestDto);
        return ResponseEntity.ok(response);
    }

    // Update
    @PutMapping("/{labelId}")
    public ResponseEntity<ProjectLabelResponseDto> updateLabel(
            @PathVariable UUID labelId,
            @RequestBody ProjectLabelUpdateRequestDto requestDto) {

        ProjectLabelResponseDto response = projectLabelService.updateLabel(labelId, requestDto);
        return ResponseEntity.ok(response);
    }

    // Get single label
    @GetMapping("/{labelId}")
    public ResponseEntity<ProjectLabelResponseDto> getLabelById(@PathVariable UUID labelId) {

        ProjectLabelResponseDto response = projectLabelService.getLabelById(labelId);
        return ResponseEntity.ok(response);
    }

    // Get all labels
    @GetMapping
    public ResponseEntity<List<ProjectLabelResponseDto>> getAllLabels() {

        List<ProjectLabelResponseDto> response = projectLabelService.getAllLabels();
        return ResponseEntity.ok(response);
    }

    // Delete
    @DeleteMapping("/{labelId}")
    public ResponseEntity<Void> deleteLabel(@PathVariable UUID labelId) {

        projectLabelService.deleteLabel(labelId);
        return ResponseEntity.noContent().build();
    }
}

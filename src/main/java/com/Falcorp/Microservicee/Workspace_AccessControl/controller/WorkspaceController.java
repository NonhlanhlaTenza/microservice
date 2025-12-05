package com.Falcorp.Microservicee.Workspace_AccessControl.controller;

import com.Falcorp.Microservicee.Workspace_AccessControl.dto.WorkspaceCreateRequestDto;
import com.Falcorp.Microservicee.Workspace_AccessControl.dto.WorkspaceResponseDto;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.Workspace;
import com.Falcorp.Microservicee.Workspace_AccessControl.service.WorkspaceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/workspaces")
@RequiredArgsConstructor
public class WorkspaceController {

    private final WorkspaceService workspaceService;

    @PostMapping
    public ResponseEntity<Workspace> createWorkspace(@Valid @RequestBody WorkspaceCreateRequestDto request) {
        return ResponseEntity.ok(workspaceService.createWorkspace(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getWorkspace(@PathVariable UUID id) {
        return ResponseEntity.ok(workspaceService.getWorkspace(id));
    }

    @GetMapping
    public ResponseEntity<List<Workspace>> getAllWorkspaces() {
        return ResponseEntity.ok(workspaceService.getAllWorkspaces());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkspace(@PathVariable UUID id) {
        workspaceService.deleteWorkspace(id);
        return ResponseEntity.noContent().build();
    }
}

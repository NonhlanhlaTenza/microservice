package com.Falcorp.Microservicee.Workspace_AccessControl.controller;

import com.Falcorp.Microservicee.Workspace_AccessControl.dto.WorkspacePermissionCreateRequestDto;
import com.Falcorp.Microservicee.Workspace_AccessControl.dto.WorkspacePermissionResponseDto;
import com.Falcorp.Microservicee.Workspace_AccessControl.service.WorkspacePermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/workspace-permissions")
@RequiredArgsConstructor
public class WorkspacePermissionController {

    private final WorkspacePermissionService permissionService;

    @PostMapping
    public ResponseEntity<Object> addPermission(
            @RequestBody WorkspacePermissionCreateRequestDto request
    ) {
        return ResponseEntity.ok(permissionService.addPermission(request));
    }

    @GetMapping("/{workspaceId}/{userId}")
    public ResponseEntity<Object> getPermission(
            @PathVariable UUID workspaceId,
            @PathVariable UUID userId
    ) {
        return ResponseEntity.ok(permissionService.getPermission(workspaceId, userId));
    }

    @DeleteMapping("/{workspaceId}/{userId}")
    public ResponseEntity<Void> deletePermission(
            @PathVariable UUID workspaceId,
            @PathVariable UUID userId
    ) {
        permissionService.removePermission(workspaceId, userId);
        return ResponseEntity.noContent().build();
    }
}

package com.Falcorp.Microservicee.Workspace_AccessControl.dto;

import java.util.UUID;

public class WorkspacePermissionCreateRequestDto {

    private UUID workspaceId;
    private UUID userId;
    private String permissionType;

    public WorkspacePermissionCreateRequestDto() {}

    public WorkspacePermissionCreateRequestDto(UUID workspaceId, UUID userId, String permissionType) {
        this.workspaceId = workspaceId;
        this.userId = userId;
        this.permissionType = permissionType;
    }

    // Getters
    public UUID getWorkspaceId() {
        return workspaceId;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getPermissionType() {
        return permissionType;
    }

    // Setters
    public void setWorkspaceId(UUID workspaceId) {
        this.workspaceId = workspaceId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public void setPermissionType(String permissionType) {
        this.permissionType = permissionType;
    }
}

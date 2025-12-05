package com.Falcorp.Microservicee.Workspace_AccessControl.dto;

import java.util.UUID;

public class WorkspaceMemberDto {

    private UUID workspaceId;
    private UUID userId;
    private String roleInWorkspace;

    public WorkspaceMemberDto() {}

    public WorkspaceMemberDto(UUID workspaceId, UUID userId, String roleInWorkspace) {
        this.workspaceId = workspaceId;
        this.userId = userId;
        this.roleInWorkspace = roleInWorkspace;
    }

    // Getters
    public UUID getWorkspaceId() {
        return workspaceId;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getRoleInWorkspace() {
        return roleInWorkspace;
    }

    // Setters
    public void setWorkspaceId(UUID workspaceId) {
        this.workspaceId = workspaceId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public void setRoleInWorkspace(String roleInWorkspace) {
        this.roleInWorkspace = roleInWorkspace;
    }
}

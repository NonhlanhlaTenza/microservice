package com.Falcorp.Microservicee.Workspace_AccessControl.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Embeddable
public class WorkspacePermissionId implements Serializable {

    private UUID workspaceId;
    private UUID userId;

    public WorkspacePermissionId() {}

    public WorkspacePermissionId(UUID workspaceId, UUID userId) {
        this.workspaceId = workspaceId;
        this.userId = userId;
    }

    public UUID getWorkspaceId() { return workspaceId; }
    public void setWorkspaceId(UUID workspaceId) { this.workspaceId = workspaceId; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WorkspacePermissionId)) return false;
        WorkspacePermissionId that = (WorkspacePermissionId) o;
        return Objects.equals(workspaceId, that.workspaceId) &&
               Objects.equals(userId, that.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(workspaceId, userId);
    }
}

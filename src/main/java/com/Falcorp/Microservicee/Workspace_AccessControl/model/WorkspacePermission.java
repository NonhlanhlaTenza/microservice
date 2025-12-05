package com.Falcorp.Microservicee.Workspace_AccessControl.model;

import com.Falcorp.Microservicee.CoreIdentity.model.User;
import com.Falcorp.Microservicee.enums.PermissionType;
import jakarta.persistence.*;

@Entity
@Table(
    name = "workspace_permissions",
    indexes = {
        @Index(name = "idx_permission_workspace", columnList = "workspace_id"),
        @Index(name = "idx_permission_user", columnList = "user_id")
    }
)

public class WorkspacePermission {

    @EmbeddedId
    private WorkspacePermissionId id;

    @ManyToOne
    @MapsId("workspaceId")
    @JoinColumn(name = "workspace_id", nullable = false)
    private Workspace workspace;

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PermissionType permissionType;

    public WorkspacePermissionId getId() { return id; }
    public void setId(WorkspacePermissionId id) { this.id = id; }

    public Workspace getWorkspace() { return workspace; }
    public void setWorkspace(Workspace workspace) { this.workspace = workspace; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public PermissionType getPermissionType() { return permissionType; }
    public void setPermissionType(PermissionType permissionType) { this.permissionType = permissionType; }
}

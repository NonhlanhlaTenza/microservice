package com.Falcorp.Microservicee.Workspace_AccessControl.service;

import com.Falcorp.Microservicee.Workspace_AccessControl.dto.WorkspacePermissionCreateRequestDto;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspacePermission;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspacePermissionId;

import java.util.List;
import java.util.UUID;

public interface WorkspacePermissionService {

    WorkspacePermission assignPermission(WorkspacePermission permission);

    WorkspacePermission getPermission(WorkspacePermissionId id);

    List<WorkspacePermission> getPermissionsByWorkspaceId(UUID workspaceId);

    void removePermission(WorkspacePermissionId id);

    Object addPermission(WorkspacePermissionCreateRequestDto request);

    Object getPermission(UUID workspaceId, UUID userId);

    void removePermission(UUID workspaceId, UUID userId);
}

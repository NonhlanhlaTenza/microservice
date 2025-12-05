package com.Falcorp.Microservicee.Workspace_AccessControl.service;

import com.Falcorp.Microservicee.exception.ResourceNotFoundException;
import com.Falcorp.Microservicee.Workspace_AccessControl.dto.WorkspacePermissionCreateRequestDto;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.Workspace;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspacePermission;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspacePermissionId;
import com.Falcorp.Microservicee.Workspace_AccessControl.repository.WorkspacePermissionRepository;
import com.Falcorp.Microservicee.Workspace_AccessControl.repository.WorkspaceRepository;
import com.Falcorp.Microservicee.Workspace_AccessControl.service.WorkspacePermissionService;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WorkspacePermissionServiceImpl implements WorkspacePermissionService {

    private final WorkspacePermissionRepository permissionRepository;
    private final WorkspaceRepository workspaceRepository;

    public WorkspacePermissionServiceImpl(
            WorkspacePermissionRepository permissionRepository,
            WorkspaceRepository workspaceRepository
    ) {
        this.permissionRepository = permissionRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Override
    public WorkspacePermission assignPermission(WorkspacePermission permission) {
        return permissionRepository.save(permission);
    }

    

    @Override
    public List<WorkspacePermission> getPermissionsByWorkspaceId(UUID workspaceId) {
    Workspace workspace = workspaceRepository.findById(workspaceId)
            .orElseThrow(() -> new ResourceNotFoundException("Workspace not found"));

    return permissionRepository.findByIdWorkspaceId(workspaceId); // ✅ pass UUID directly
}

    @Override
    public void removePermission(WorkspacePermissionId id) {
        WorkspacePermission permission = getPermission(id);
        permissionRepository.delete(permission);
    }

    @Override
    public Object addPermission(WorkspacePermissionCreateRequestDto request) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addPermission'");
    }

    @Override
    public Object getPermission(UUID workspaceId, UUID userId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPermission'");
    }

    @Override
    public void removePermission(UUID workspaceId, UUID userId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removePermission'");
    }

    @Override
    public WorkspacePermission getPermission(WorkspacePermissionId id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPermission'");
    }
}

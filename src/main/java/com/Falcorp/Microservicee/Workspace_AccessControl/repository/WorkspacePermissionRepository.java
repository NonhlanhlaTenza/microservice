package com.Falcorp.Microservicee.Workspace_AccessControl.repository;

import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspacePermission;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspacePermissionId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository

public interface WorkspacePermissionRepository extends JpaRepository<WorkspacePermission, WorkspacePermissionId> {
    
    // Corrected: Use UUID instead of String
    List<WorkspacePermission> findByIdWorkspaceId(UUID workspaceId);

}


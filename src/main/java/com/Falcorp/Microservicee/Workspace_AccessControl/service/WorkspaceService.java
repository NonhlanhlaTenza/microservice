package com.Falcorp.Microservicee.Workspace_AccessControl.service;

import com.Falcorp.Microservicee.Workspace_AccessControl.dto.WorkspaceCreateRequestDto;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.Workspace;

import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

public interface WorkspaceService {

    Workspace createWorkspace(WorkspaceCreateRequestDto request);

    Workspace getWorkspaceById(UUID id);

    List<Workspace> getAllWorkspaces();

    void deleteWorkspace(UUID id);

    Object getWorkspace(UUID id);

    Workspace createWorkspace(Workspace workspace);
}

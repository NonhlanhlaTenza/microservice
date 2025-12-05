package com.Falcorp.Microservicee.Workspace_AccessControl.service;

import com.Falcorp.Microservicee.Workspace_AccessControl.dto.WorkspaceCreateRequestDto;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.Workspace;
import com.Falcorp.Microservicee.Workspace_AccessControl.repository.WorkspaceRepository;
import com.Falcorp.Microservicee.Workspace_AccessControl.service.WorkspaceService;
import com.Falcorp.Microservicee.CoreIdentity.model.Client;
import com.Falcorp.Microservicee.CoreIdentity.model.User;
import com.Falcorp.Microservicee.CoreIdentity.repository.ClientRepository;
import com.Falcorp.Microservicee.CoreIdentity.repository.UserRepository;
import com.Falcorp.Microservicee.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WorkspaceServiceImpl implements WorkspaceService {

    private final WorkspaceRepository workspaceRepository;
    private final ClientRepository clientRepository;
    private final UserRepository userRepository;

    public WorkspaceServiceImpl(
            WorkspaceRepository workspaceRepository,
            ClientRepository clientRepository,
            UserRepository userRepository
    ) {
        this.workspaceRepository = workspaceRepository;
        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Workspace createWorkspace(Workspace workspace) {

        // Validate Client exists
        UUID clientId = ((Client) workspace.getClient()).getClientId();
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found"));
        workspace.setClient(client);

        // Validate createdBy admin if provided
        if (workspace.getCreatedBy() != null) {
            UUID createdById = ((User) workspace.getCreatedBy()).getUserId();
            User admin = userRepository.findById(createdById)
                    .orElseThrow(() -> new ResourceNotFoundException("Admin user not found"));
            workspace.setCreatedBy(admin);
        }

        // Validate delivery manager if provided
        if (workspace.getDeliveryManager() != null) {
            UUID deliveryManagerId = ((User) workspace.getDeliveryManager()).getUserId();
            User manager = userRepository.findById(deliveryManagerId)
                    .orElseThrow(() -> new ResourceNotFoundException("Delivery Manager not found"));
            workspace.setDeliveryManager(manager);
        }

        return workspaceRepository.save(workspace);
    }

    @Override
    public Workspace createWorkspace(WorkspaceCreateRequestDto request) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createWorkspace'");
    }

    @Override
    public Workspace getWorkspaceById(UUID id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getWorkspaceById'");
    }

    @Override
    public List<Workspace> getAllWorkspaces() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAllWorkspaces'");
    }

    @Override
    public void deleteWorkspace(UUID id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteWorkspace'");
    }

    @Override
    public Object getWorkspace(UUID id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getWorkspace'");
    }
}
    
package com.Falcorp.Microservicee.Workspace_AccessControl.model;

import com.Falcorp.Microservicee.CoreIdentity.model.Client;
import com.Falcorp.Microservicee.CoreIdentity.model.User;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.WorkspaceMember;
import com.Falcorp.Microservicee.Projects_Labels.model.Project;
import jakarta.persistence.*;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(
    name = "workspaces",
    indexes = {
        @Index(name = "idx_workspace_name", columnList = "name"),
        @Index(name = "idx_workspace_client_id", columnList = "client_id")
    }
)
public class Workspace {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID workspaceId;

    @Column(nullable = false, length = 100)
    private String name;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "created_by_admin_id")
    private User createdBy;

    @ManyToOne
    @JoinColumn(name = "delivery_manager_id")
    private User deliveryManager;

    @OneToMany(mappedBy = "workspace")
    private Set<WorkspaceMember> members;

   @OneToMany(mappedBy = "workspace")
    private Set<Project> projects;

    @OneToMany(mappedBy = "workspace")
    private Set<WorkspacePermission> permissions;

    public Object getClient() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClient'");
    }

    public void setClient(Client client2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setClient'");
    }

    public Object getCreatedBy() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCreatedBy'");
    }

    public void setCreatedBy(User admin) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setCreatedBy'");
    }

    public Object getDeliveryManager() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getDeliveryManager'");
    }

    public void setDeliveryManager(User manager) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setDeliveryManager'");
    } 

    // Getters and setters...
}

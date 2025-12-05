package com.Falcorp.Microservicee.CoreIdentity.model;

import com.Falcorp.Microservicee.Workspace_AccessControl.model.Workspace;
import jakarta.persistence.*;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(
        name = "clients",
        indexes = {
                @Index(name = "idx_client_company_name", columnList = "company_name")
        }
)
public class Client extends PersonProfile {

    @Column(name = "company_name", length = 100)
    private String companyName;

    @Column(length = 50)
    private String department;

    // One-to-Many with Workspace
    @OneToMany(mappedBy = "client")
    private Set<Workspace> workspaces;

    // Getters and Setters
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public Set<Workspace> getWorkspaces() { return workspaces; }
    public void setWorkspaces(Set<Workspace> workspaces) { this.workspaces = workspaces; }
    public UUID getClientId() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getClientId'");
    }
}

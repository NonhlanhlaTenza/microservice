package com.Falcorp.Microservicee.Projects_Labels.model;

import com.Falcorp.Microservicee.CoreIdentity.model.User;
import com.Falcorp.Microservicee.Workspace_AccessControl.model.Workspace;
import jakarta.persistence.*;
import org.hibernate.annotations.GenericGenerator;
import lombok.*;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(
    name = "project",
    indexes = {
        @Index(name = "idx_project_name", columnList = "name"),
        @Index(name = "idx_project_workspace", columnList = "workspace_id")
    }
)
public class Project {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "project_id", updatable = false, nullable = false)
    private UUID projectId;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "billing_type", length = 50)
    private String billingType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workspace_id", nullable = false)
    private Workspace workspace;

    /* @ManyToMany
    @JoinTable(
        name = "project_label_map",
        joinColumns = @JoinColumn(name = "project_id"),
        inverseJoinColumns = @JoinColumn(name = "label_id")
    )
     private Set<ProjectLabel> labels; */

    /* @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Task> tasks; */

    @ManyToMany
    @JoinTable(
        name = "project_assigned_users",
        joinColumns = @JoinColumn(name = "project_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<User> assignedTo;

    // Constructors
    public Project() {}

    // Getters and Setters
    public UUID getProjectId() { return projectId; }
    public void setProjectId(UUID projectId) { this.projectId = projectId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getBillingType() { return billingType; }
    public void setBillingType(String billingType) { this.billingType = billingType; }

    public Workspace getWorkspace() { return workspace; }
    public void setWorkspace(Workspace workspace) { this.workspace = workspace; }

    /* public Set<ProjectLabel> getLabels() { return labels; }
    public void setLabels(Set<ProjectLabel> labels) { this.labels = labels; }

    public List<Task> getTasks() { return tasks; }
    public void setTasks(List<Task> tasks) { this.tasks = tasks; } */

    public Set<User> getAssignedTo() { return assignedTo; }
    public void setAssignedTo(Set<User> assignedTo) { this.assignedTo = assignedTo; }

    public void setLabels(Set<Project> labels) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setLabels'");
    }
}

package com.Falcorp.Microservicee.Projects_Labels.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(
        name = "project_labels",
        indexes = {
                @Index(name = "idx_label_name", columnList = "name"),
                @Index(name = "idx_label_id", columnList = "label_id")
        }
)
public class ProjectLabel {

    @Id
    @GeneratedValue
    @Column(name = "label_id", updatable = false, nullable = false)
    private UUID labelId;

    @Column(name = "name", nullable = false, unique = true, length = 100)
    private String name;

    // Many-to-Many with Projects
    @ManyToMany(mappedBy = "labels", fetch = FetchType.LAZY)
    private Set<Project> projects = new HashSet<>();

    // ------------------ GETTERS & SETTERS ------------------

    public UUID getLabelId() {
        return labelId;
    }

    public void setLabelId(UUID labelId) {
        this.labelId = labelId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Project> getProjects() {
        return projects;
    }

    public void setProjects(Set<Project> projects) {
        this.projects = projects;
    }
}

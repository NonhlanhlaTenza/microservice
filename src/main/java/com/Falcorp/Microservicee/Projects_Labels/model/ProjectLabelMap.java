/* package com.Falcorp.Microservices.Projects_Labels.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "project_label_map",
    indexes = {
        @Index(name = "idx_plm_project", columnList = "project_id"),
        @Index(name = "idx_plm_label", columnList = "label_id")
    }
)
@Getter @Setter
public class ProjectLabelMap {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    @ManyToOne
    @JoinColumn(name = "label_id")
    private ProjectLabel label;
}
 */
package com.Falcorp.Microservicee.Workspace_AccessControl.model;

import com.Falcorp.Microservicee.CoreIdentity.model.User;
import jakarta.persistence.*;
import com.Falcorp.Microservicee.enums.Role;
import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(
    name = "workspace_members",
    indexes = {
        @Index(name = "idx_member_workspace", columnList = "workspace_id"),
        @Index(name = "idx_member_user", columnList = "user_id")
    }
)
@IdClass(WorkspaceMemberId.class)
public class WorkspaceMember {

    @Id
    @ManyToOne
    @JoinColumn(name = "workspace_id", nullable = false)
    private Workspace workspace;

    @Id
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role roleInWorkspace;

    // Getters and setters
}

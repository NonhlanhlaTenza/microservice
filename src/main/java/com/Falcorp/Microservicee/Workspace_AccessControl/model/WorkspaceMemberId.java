package com.Falcorp.Microservicee.Workspace_AccessControl.model;

import java.io.Serializable;
import java.util.UUID;

public class WorkspaceMemberId implements Serializable {
    private UUID workspace;
    private UUID user;

    public WorkspaceMemberId() {}

    public WorkspaceMemberId(UUID workspace, UUID user) {
        this.workspace = workspace;
        this.user = user;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WorkspaceMemberId)) return false;
        WorkspaceMemberId that = (WorkspaceMemberId) o;
        return workspace.equals(that.workspace) && user.equals(that.user);
    }

    @Override
    public int hashCode() {
        return workspace.hashCode() + user.hashCode();
    }
}

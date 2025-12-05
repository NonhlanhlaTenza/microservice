package com.Falcorp.Microservicee.Workspace_AccessControl.dto;

public class WorkspaceUpdateRequestDto {

    private String name;
    private Boolean active;

    public WorkspaceUpdateRequestDto() {}

    public WorkspaceUpdateRequestDto(String name, Boolean active) {
        this.name = name;
        this.active = active;
    }

    // Getters
    public String getName() {
        return name;
    }

    public Boolean getActive() {
        return active;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}

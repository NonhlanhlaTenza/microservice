package com.Falcorp.Microservicee.Workspace_AccessControl.dto;

public class WorkspaceCreateRequestDto {

    private String name;
    private String code;
    private Boolean active;
    private String tenantId; // composite key part

    public WorkspaceCreateRequestDto() {}

    public WorkspaceCreateRequestDto(String name, String code, Boolean active, String tenantId) {
        this.name = name;
        this.code = code;
        this.active = active;
        this.tenantId = tenantId;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Boolean getActive() {
        return active;
    }

    public String getTenantId() {
        return tenantId;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }
}

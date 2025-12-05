package com.Falcorp.Microservicee.Workspace_AccessControl.dto;

import java.util.UUID;

public class WorkspaceResponseDto {

    private String tenantId;
    private UUID id;
    private String name;
    private String code;
    private Boolean active;

    public WorkspaceResponseDto() {}

    public WorkspaceResponseDto(String tenantId, UUID id, String name, String code, Boolean active) {
        this.tenantId = tenantId;
        this.id = id;
        this.name = name;
        this.code = code;
        this.active = active;
    }

    // Getters
    public String getTenantId() {
        return tenantId;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Boolean getActive() {
        return active;
    }

    // Setters
    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}

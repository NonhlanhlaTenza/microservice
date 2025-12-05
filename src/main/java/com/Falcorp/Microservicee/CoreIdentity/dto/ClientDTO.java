package com.Falcorp.Microservicee.CoreIdentity.dto;

import com.Falcorp.Microservicee.enums.Role;
import com.Falcorp.Microservicee.enums.Status;

import java.util.UUID;

public class ClientDTO {

    private UUID id;
    private String fullName;
    private String cellNo;
    private String email;
    private Role role;
    private Status status;
    private String companyName;
    private String department;

    // Getters and setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getCellNo() { return cellNo; }
    public void setCellNo(String cellNo) { this.cellNo = cellNo; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}


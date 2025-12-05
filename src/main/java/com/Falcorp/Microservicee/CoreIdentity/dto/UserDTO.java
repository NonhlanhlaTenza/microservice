package com.Falcorp.Microservicee.CoreIdentity.dto;

import com.Falcorp.Microservicee.enums.EmployeeType;
import com.Falcorp.Microservicee.enums.Role;
import com.Falcorp.Microservicee.enums.Status;

import java.util.UUID;

public class UserDTO {

    private UUID id;
    private String fullName;
    private String cellNo;
    private String email;
    private Role role;
    private Status status;
    private String businessUnit;
    private String employeeId;
    private EmployeeType employeeType;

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

    public String getBusinessUnit() { return businessUnit; }
    public void setBusinessUnit(String businessUnit) { this.businessUnit = businessUnit; }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public EmployeeType getEmployeeType() { return employeeType; }
    public void setEmployeeType(EmployeeType employeeType) { this.employeeType = employeeType; }
}


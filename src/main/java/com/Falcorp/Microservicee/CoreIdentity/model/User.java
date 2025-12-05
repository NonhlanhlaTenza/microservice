package com.Falcorp.Microservicee.CoreIdentity.model;

import com.Falcorp.Microservicee.enums.EmployeeType;
import jakarta.persistence.*;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(
        name = "users",
        indexes = {
                @Index(name = "idx_user_employee_id", columnList = "employee_id")
        }
)
public class User extends PersonProfile {

    @Column(name = "business_unit", length = 50)
    private String businessUnit;

    @Column(name = "employee_id", unique = true, length = 50)
    private String employeeId;

    @Enumerated(EnumType.STRING)
    @Column(name = "employee_type", length = 20)
    private EmployeeType employeeType;

    // Many-to-Many with Project
    @ManyToMany
    @JoinTable(
            name = "user_project",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "project_id")
    )
   /* // private Set<Project> assignedProjects;

    // One-to-Many with TimeEntry
    @OneToMany(mappedBy = "user")
    private Set<TimeEntry> timeEntries; */

    // Getters and Setters
    public String getBusinessUnit() { return businessUnit; }
    public void setBusinessUnit(String businessUnit) { this.businessUnit = businessUnit; }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public EmployeeType getEmployeeType() { return employeeType; }
    public void setEmployeeType(EmployeeType employeeType) { this.employeeType = employeeType; }
    public UUID getUserId() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getUserId'");
    }

/*     public Set<Project> getAssignedProjects() { return assignedProjects; }
    public void setAssignedProjects(Set<Project> assignedProjects) { this.assignedProjects = assignedProjects; }

    public Set<TimeEntry> getTimeEntries() { return timeEntries; }
    public void setTimeEntries(Set<TimeEntry> timeEntries) { this.timeEntries = timeEntries; }
*/
}

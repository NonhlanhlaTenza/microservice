package com.Falcorp.Microservicee.Projects_Labels.dto;

import lombok.*;
import jakarta.validation.constraints.*;



@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ProjectCreateDto {
    @NotBlank String name;
    String description;
    String billingType;
    @NotBlank String workspaceId;
}


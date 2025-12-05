package com.Falcorp.Microservicee.Projects_Labels.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class ProjectLabelUpdateRequestDto {

    @NotBlank(message = "Label name cannot be empty")
    private String name;
}

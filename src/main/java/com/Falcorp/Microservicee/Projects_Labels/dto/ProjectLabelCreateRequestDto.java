package com.Falcorp.Microservicee.Projects_Labels.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class ProjectLabelCreateRequestDto {

    @NotBlank(message = "Label name is required")
    private String name;
}

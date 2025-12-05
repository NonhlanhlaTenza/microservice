package com.Falcorp.Microservicee.Projects_Labels.dto;

import lombok.Data;
import java.util.List;
import java.util.UUID;

@Data
public class ProjectLabelResponseDto {

    private UUID labelId;
    private String name;

    // Returning only project IDs to keep response clean
    private List<UUID> projectIds;
}

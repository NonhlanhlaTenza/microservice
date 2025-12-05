package com.Falcorp.Microservicee.Projects_Labels.service;

import com.Falcorp.Microservicee.Projects_Labels.dto.ProjectLabelCreateRequestDto;
import com.Falcorp.Microservicee.Projects_Labels.dto.ProjectLabelResponseDto;
import com.Falcorp.Microservicee.Projects_Labels.dto.ProjectLabelUpdateRequestDto;
import com.Falcorp.Microservicee.Projects_Labels.model.ProjectLabel;

import java.util.List;
import java.util.UUID;

public interface ProjectLabelService {

    ProjectLabelResponseDto createLabel(ProjectLabelCreateRequestDto requestDto);

    ProjectLabelResponseDto updateLabel(UUID labelId, ProjectLabelUpdateRequestDto requestDto);

    ProjectLabelResponseDto getLabelById(UUID labelId);

    List<ProjectLabelResponseDto> getAllLabels();

    void deleteLabel(UUID labelId);
}

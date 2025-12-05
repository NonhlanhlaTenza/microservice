package com.Falcorp.Microservicee.Projects_Labels.service;

import com.Falcorp.Microservicee.Projects_Labels.model.ProjectLabel;
import com.Falcorp.Microservicee.Projects_Labels.repository.ProjectLabelRepository;
import com.Falcorp.Microservicee.Projects_Labels.service.ProjectLabelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProjectLabelServiceImpl implements ProjectLabelService {

    private final ProjectLabelRepository labelRepository;

    @Override
    public ProjectLabel createLabel(ProjectLabel label) {
        if (labelRepository.existsByName(label.getName())) {
            throw new RuntimeException("Label name already exists");
        }
        return labelRepository.save(label);
    }

    @Override
    public ProjectLabel updateLabel(UUID labelId, ProjectLabel updatedLabel) {
        ProjectLabel label = labelRepository.findById(labelId)
                .orElseThrow(() -> new RuntimeException("Label not found"));

        label.setName(updatedLabel.getName());
        return labelRepository.save(label);
    }

    @Override
    public ProjectLabel getLabelById(UUID labelId) {
        return labelRepository.findById(labelId)
                .orElseThrow(() -> new RuntimeException("Label not found"));
    }

    @Override
    public List<ProjectLabel> getAllLabels() {
        return labelRepository.findAll();
    }

    @Override
    public void deleteLabel(UUID labelId) {
        if (!labelRepository.existsById(labelId)) {
            throw new RuntimeException("Label not found");
        }
        labelRepository.deleteById(labelId);
    }
}

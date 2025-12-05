/* package com.Falcorp.Microservices.Projects_Labels.service;

import com.Falcorp.Microservices.Projects_Labels.dto.ProjectLabelMapDto;
import com.Falcorp.Microservices.Projects_Labels.model.ProjectLabelMap;
import com.Falcorp.Microservices.Projects_Labels.repository.ProjectLabelMapRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

// -------------------- SERVICE INTERFACE --------------------

public interface ProjectLabelMapService {

    ProjectLabelMap createMapping(ProjectLabelMap mapping);

    void deleteMapping(UUID id);

    ProjectLabelMap getMappingById(UUID id);

    ProjectLabelMap getMappingById(String id);

    List<ProjectLabelMap> getAllMappings();

    ProjectLabelMap updateMapping(String id, ProjectLabelMap mapping);

    void deleteMapping(String id);

    ProjectLabelMapDto create(ProjectLabelMapDto dto);

    Object listByProject(String projectId);

    void delete(String projectId, String labelId);
}

// -------------------- SERVICE IMPLEMENTATION --------------------

@Service
@RequiredArgsConstructor
class ProjectLabelMapServiceImpl implements ProjectLabelMapService {

    private final ProjectLabelMapRepository mappingRepository;

    @Override
    public ProjectLabelMap createMapping(ProjectLabelMap mapping) {
        return mappingRepository.save(mapping);
    }

    @Override
    public ProjectLabelMap getMappingById(UUID id) {
        return mappingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mapping not found"));
    }

    @Override
    public List<ProjectLabelMap> getAllMappings() {
        return mappingRepository.findAll();
    }

    @Override
    public ProjectLabelMap updateMapping(String id, ProjectLabelMap mapping) {
        ProjectLabelMap existing = getMappingById(id);

        existing.setProject(mapping.getProject());
        existing.setLabel(mapping.getLabel());

        return mappingRepository.save(existing);
    }

    @Override
    public void deleteMapping(UUID id) {
        mappingRepository.deleteById(id);
    }

    @Override
    public ProjectLabelMap getMappingById(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMappingById'");
    }

    @Override
    public void deleteMapping(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteMapping'");
    }

    @Override
    public ProjectLabelMapDto create(ProjectLabelMapDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'create'");
    }

    @Override
    public Object listByProject(String projectId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listByProject'");
    }

    @Override
    public void delete(String projectId, String labelId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }
}
 */
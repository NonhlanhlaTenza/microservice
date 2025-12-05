package com.Falcorp.Microservicee.Projects_Labels.service;

import com.Falcorp.Microservicee.Projects_Labels.model.Project;
//import com.Falcorp.Microservicee.Projects_Labels.model.ProjectLabel;
import com.Falcorp.Microservicee.Projects_Labels.repository.ProjectRepository;
//import com.Falcorp.Microservicee.Projects_Labels.repository.ProjectLabelRepository;
import com.Falcorp.Microservicee.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    //private final ProjectLabelRepository labelRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository){
                              //ProjectLabelRepository labelRepository) {
        this.projectRepository = projectRepository;
       // this.labelRepository = labelRepository;
    }

    @Override
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    @Override
    public Project updateProject(UUID projectId, Project updatedProject) {
        Project existing = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        existing.setName(updatedProject.getName());
        existing.setDescription(updatedProject.getDescription());
        existing.setBillingType(updatedProject.getBillingType());
        existing.setAssignedTo(updatedProject.getAssignedTo());
        existing.setWorkspace(updatedProject.getWorkspace());

        return projectRepository.save(existing);
    }

    @Override
    public Project getProjectById(UUID projectId) {
        return projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public void deleteProject(UUID projectId) {
        Project existing = getProjectById(projectId);
        projectRepository.delete(existing);
    }

    @Override
    public Project assignLabels(UUID projectId, List<UUID> labelIds) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'assignLabels'");
    }

   /*  @Override
    public Project assignLabels(UUID projectId, List<UUID> labelIds) {
        Project project = getProjectById(projectId);

        List<ProjectLabel> labels = labelRepository.findAllById(labelIds);
        if (labels.size() != labelIds.size()) {
            throw new ResourceNotFoundException("One or more labels were not found");
        }

        project.setLabels(labels);
        return projectRepository.save(project);
    } */
}

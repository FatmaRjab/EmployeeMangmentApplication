package org.iset.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.iset.dtos.ProjectDTO;
import org.iset.entities.Department;
import org.iset.entities.Project;
import org.iset.exceptions.ProjectNotFoundException;
import org.iset.mappers.ProjectMappers;
import org.iset.repositories.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
@Slf4j
public class ProjectService {
    private ProjectMappers projectMappers;
    private ProjectRepository projectRepository;

    public ProjectDTO save(ProjectDTO projectDTO) {
        Project project = projectMappers.fromProjectDtoToProject(projectDTO);
        Project savedProject = projectRepository.save(project);
        return projectMappers.fromProjectToProjectDto(savedProject);
    }

    public List<ProjectDTO> listProject() {
        List<Project> projects = projectRepository.findAll();
        return projects.stream()
                .map(project -> projectMappers.fromProjectToProjectDto(project))
                .collect(Collectors.toList());
    }

    public ProjectDTO getProject(Long projectId) throws ProjectNotFoundException {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project Not found"));
        return projectMappers.fromProjectToProjectDto(project);

    }

    public void deleteProject(Long projectId) {
        projectRepository.deleteById(projectId);
    }

    public List<ProjectDTO> searchProject(String name) {
        List<Project> projects = projectRepository.searchProject(name);
        return projects.stream().map(proj -> projectMappers.fromProjectToProjectDto(proj)).collect(Collectors.toList());

    }
}

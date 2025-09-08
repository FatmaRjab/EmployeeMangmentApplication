package org.iset.mappers;
import org.iset.dtos.ProjectDTO;
import org.iset.entities.Project;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service

public class ProjectMappers {
    public Project fromProjectDtoToProject(ProjectDTO projectDTO) {
        Project project = new Project();
        BeanUtils.copyProperties(projectDTO, project);
        return project;
    }

    public ProjectDTO fromProjectToProjectDto(Project project) {
        ProjectDTO projectDTO = new ProjectDTO();
        BeanUtils.copyProperties(project, projectDTO);
        return projectDTO;
    }
}

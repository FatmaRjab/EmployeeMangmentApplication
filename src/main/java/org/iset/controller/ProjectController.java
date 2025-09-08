package org.iset.controller;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.iset.dtos.ProjectDTO;
import org.iset.exceptions.ProjectNotFoundException;
import org.iset.services.ProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@Slf4j
@CrossOrigin("*")
public class ProjectController {
    private ProjectService projectService;

    @PostMapping("/project")
    public ProjectDTO saveProject(@RequestBody ProjectDTO projectDTO) {

        return projectService.save(projectDTO);
    }
    @GetMapping("/projectsList")
    public List<ProjectDTO> getProjects() {
        return projectService.listProject();

    }
    @GetMapping("/project/{id}")
    public ProjectDTO getProject(@PathVariable(name = "id") Long projectId) throws ProjectNotFoundException {
        return projectService.getProject(projectId);
    }

    @GetMapping("/project/search")
    public List<ProjectDTO> searchProject(@RequestParam(name = "name", defaultValue = "") String name) {
        return projectService.searchProject("%" + name + "%");
    }

    @DeleteMapping("/project/{id}")
    public void deleteProject(@PathVariable Long id) {

        projectService.deleteProject(id);
    }

    @PutMapping("/project/{projectId}")
    public ProjectDTO updateProject(@PathVariable Long projectId, @RequestBody ProjectDTO projectDTO) {
        projectDTO.setId(projectId);
        return projectService.save(projectDTO);
    }
}

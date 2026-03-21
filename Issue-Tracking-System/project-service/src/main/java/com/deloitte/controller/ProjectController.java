package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.CreateProjectDto;
import com.deloitte.dto.Issue;
import com.deloitte.dto.UpdateProjectDto;
import com.deloitte.entity.Project;
import com.deloitte.exception.InvalidProjectDateException;
import com.deloitte.service.ProjectService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;


@RestController
// @CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("${endpoint.project.root}")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @Operation(summary="Create a new Project")
    @PostMapping
    public ResponseEntity<Project> createProject(@Valid @RequestBody CreateProjectDto dto) {

   
        Project project = projectService.createProject(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(project);
    }

    @Operation(summary="Update Project Details")  
    @PutMapping("${endpoint.project.update}")
    public ResponseEntity<Project> updateProject(@PathVariable int projectId,
                                                 @Valid @RequestBody UpdateProjectDto dto) {

        Project project = projectService.updateProject(projectId, dto);
        return ResponseEntity.status(HttpStatus.OK).body(project);
    }

    @Operation(summary="Get Project Details By ProjectId")
    @GetMapping("${endpoint.project.id}")
    public ResponseEntity<Project> getProject(@PathVariable int projectId) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(projectService.getProjectById(projectId));
    }

    @Operation(summary="Get a List of all Projects")
    @GetMapping
    public ResponseEntity<List<Project>> getAllProjects() {

        List<Project> projects = projectService.getAllProjects();
        return ResponseEntity.status(HttpStatus.OK).body(projects);
    }

    @Operation(summary="Delete Project with ProjectId")
    @DeleteMapping("${endpoint.project.delete}")
    public ResponseEntity<String> deleteProject(@PathVariable int projectId) {

        projectService.deleteProject(projectId);
        return ResponseEntity.status(HttpStatus.OK)
                .body("Project deleted successfully");
    }

    @Operation(summary="Get Projects By OwnerId")
    @GetMapping("${endpoint.project.owner}")
    public ResponseEntity<List<Project>> getProjectsByOwner(@PathVariable int ownerId) {

        return ResponseEntity.status(HttpStatus.OK)
                .body(projectService.getProjectsByOwner(ownerId));
    }

    @Operation(summary="Get all Issues In a Project")
    @GetMapping("${endpoint.project.issues}")
    public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable int projectId) {

        List<Issue> issues = projectService.getIssuesByProject(projectId);
        return ResponseEntity.status(HttpStatus.OK).body(issues);
    }

    @Operation(summary="Get all Issues of project using projectName")
    @GetMapping("${endpoint.project.projectNameIssues}")
    public ResponseEntity<List<Issue>> getIssuesByProjectName(@PathVariable String projectName) {

        List<Issue> issues = projectService.getIssueByProjectName(projectName);
        return ResponseEntity.status(HttpStatus.OK).body(issues);
    }
}
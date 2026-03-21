package com.deloitte.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.dto.CreateProjectDto;
import com.deloitte.dto.Issue;
import com.deloitte.dto.UpdateProjectDto;
import com.deloitte.entity.Project;
import com.deloitte.exception.InvalidProjectDateException;
import com.deloitte.exception.ProjectNotFoundException;
import com.deloitte.feigns.IssueFeign;
import com.deloitte.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {

    private static final Logger log = LoggerFactory.getLogger(ProjectServiceImpl.class);

    @Autowired
    ProjectRepository projectRepository;

    @Autowired
    IssueFeign issueFeign;

    @Override
    public Project createProject(CreateProjectDto dto) {
       
        if (dto.getStartDate().isAfter(dto.getEndDate())) {
        
            throw new InvalidProjectDateException("Start date cannot be after end date");
        }

        Project project = new Project();
        project.setProjectOwner(dto.getProjectOwner());
        project.setProjectName(dto.getProjectName());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        
        Project saved = projectRepository.save(project);
        log.info("Created project: projectId={}, name='{}'", saved.getProjectId(), saved.getProjectName());
   
        return saved;
    }

    @Override
    public Project updateProject(int id, UpdateProjectDto dto) {
      
        if (dto.getStartDate().isAfter(dto.getEndDate())) {
            log.warn("Invalid project date range for update");
            throw new InvalidProjectDateException("Start date cannot be after end date");
        }

        Project existing = projectRepository.findById(id)
                .orElseThrow(() -> {
                    return new ProjectNotFoundException("Project not found with id " + id);
                });

        existing.setProjectName(dto.getProjectName());
        existing.setStartDate(dto.getStartDate());
        existing.setEndDate(dto.getEndDate());

        Project saved = projectRepository.save(existing);
        return saved;
    }

    @Override
    public Project getProjectById(int id) {
        log.debug("Fetching project by id: projectId={}", id);
        return projectRepository.findById(id)
                .orElseThrow(() -> {
                    return new ProjectNotFoundException("Project not found with id " + id);
                });
    }

    @Override
    public List<Project> getAllProjects() {
        List<Project> projects = projectRepository.findAll();
        log.info("Fetched all projects: count={}", projects.size());
        return projects;
    }

    @Override
    public void deleteProject(int id) {
    	
        log.info("Deleting project: projectId={}", id);
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> {
                   
                    return new ProjectNotFoundException("Project not found with id " + id);
                });

        projectRepository.delete(project);
        log.info("Deleted project: projectId={}", id);
    }

    @Override
    public List<Project> getProjectsByOwner(int ownerId) {
        log.debug("Fetching projects by owner: ownerId={}", ownerId);
        List<Project> projects = projectRepository.findByProjectOwner(ownerId);
       
        return projects;
    }

    @Override
    public List<Issue> getIssuesByProject(int projectId) {
        log.info("Fetching issues by project: projectId={}", projectId);


        projectRepository.findById(projectId)
                .orElseThrow(() -> {
                    return new ProjectNotFoundException("Project not found with id " + projectId);
                });

        List<Issue> issues = issueFeign.getIssuesByProject(projectId);
        return issues;
    }

    @Override
    public List<Issue> getIssueByProjectName(String projectName) {
      

        Project project = projectRepository.findByProjectName(projectName);
        if (project == null) {
        	
            log.warn("Project not found by name for issues fetch: projectName='{}'", projectName);
            throw new ProjectNotFoundException("Project not found with name " + projectName);
        }

        List<Issue> issues = issueFeign.getIssuesByProject(project.getProjectId());
        
        return issues;
    }
}
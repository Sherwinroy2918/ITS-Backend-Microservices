package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.CreateProjectDto;
import com.deloitte.dto.Issue;
import com.deloitte.dto.UpdateProjectDto;
import com.deloitte.entity.Project;

public interface ProjectService {
	
	    Project createProject(CreateProjectDto dto);

	    List<Project> getAllProjects();

	    Project getProjectById(int projectId);

	    Project updateProject(int id, UpdateProjectDto dto);

	    void deleteProject(int projectId);

	    List<Project> getProjectsByOwner(int ownerId);
	    
	    List<Issue> getIssuesByProject(int projectId);
	    
	    List<Issue> getIssueByProjectName(String projectName);

}

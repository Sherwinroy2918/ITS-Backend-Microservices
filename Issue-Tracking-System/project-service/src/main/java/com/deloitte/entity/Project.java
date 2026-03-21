package com.deloitte.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name="project")
public class Project {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="project_id")
	private int projectId;

	@Column(name="project_owner" , nullable=false)
	private int projectOwner;

	@Column(name="project_name" , nullable=false)
	private String projectName;

	@Column(name="start_date" , nullable=false)
	private LocalDate startDate;

	@Column(name="end_date" , nullable=false)
	private LocalDate endDate;

	
	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public int getProjectOwner() {
		return projectOwner;
	}

	public void setProjectOwner(int projectOwner) {
		this.projectOwner = projectOwner;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
}

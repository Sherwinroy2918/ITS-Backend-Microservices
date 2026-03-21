package com.deloitte.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UpdateIssueDto {
	@NotNull(message ="Assignee Id is required")
	private int assignee; 
	@NotBlank(message ="Summary cannot be empty")
	private String summary;
	@NotBlank(message ="Description cannot be empty")
    private String description;
	@NotBlank(message ="Priority cannot be empty")
    private String priority;
	@NotBlank(message ="Status cannot be empty")
    private String status;
	@NotBlank(message ="Type cannot be empty")
    private String type;
	@NotBlank(message ="Sprint cannot be empty")
    private String sprint;
	@Min(value=1, message ="StoryPoint must be atleast 1")
    private int storyPoint;
	@NotBlank(message ="Tags cannot be empty")
    private String tags;
    
	public int getAssignee() {
		return assignee;
	}
	public void setAssignee(int assignee) {
		this.assignee = assignee;
	}
	public String getSummary() {
		return summary;
	}
	public void setSummary(String summary) {
		this.summary = summary;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getPriority() {
		return priority;
	}
	public void setPriority(String priority) {
		this.priority = priority;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getSprint() {
		return sprint;
	}
	public void setSprint(String sprint) {
		this.sprint = sprint;
	}
	public int getStoryPoint() {
		return storyPoint;
	}
	public void setStoryPoint(int storyPoint) {
		this.storyPoint = storyPoint;
	}
	public String getTags() {
		return tags;
	}
	public void setTags(String tags) {
		this.tags = tags;
	}
    
    

}

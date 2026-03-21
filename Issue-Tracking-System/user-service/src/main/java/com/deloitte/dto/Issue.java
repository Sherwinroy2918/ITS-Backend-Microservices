package com.deloitte.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Issue {

    private int issueId;

    private int assignee;

    private int createdBy;

    private int projectId;

    private String summary;

    private String description;

    private String priority;

    private String status;

    private String type;

    private String sprint;

    private int storyPoint;

    private String tags;

    private LocalDate createdOn;

    private LocalDate lastUpdated;

//    public int getIssueId() {
//        return issueId;
//    }
//
//    public void setIssueId(int issueId) {
//        this.issueId = issueId;
//    }
//
//    public int getAssignee() {
//        return assignee;
//    }
//
//    public void setAssignee(int assignee) {
//        this.assignee = assignee;
//    }
//
//    public int getCreatedBy() {
//        return createdBy;
//    }
//
//    public void setCreatedBy(int createdBy) {
//        this.createdBy = createdBy;
//    }
//
//    public int getProjectId() {
//        return projectId;
//    }
//
//    public void setProjectId(int projectId) {
//        this.projectId = projectId;
//    }
//
//    public String getSummary() {
//        return summary;
//    }
//
//    public void setSummary(String summary) {
//        this.summary = summary;
//    }
//
//    public String getDescription() {
//        return description;
//    }
//
//    public void setDescription(String description) {
//        this.description = description;
//    }
//
//    public String getPriority() {
//        return priority;
//    }
//
//    public void setPriority(String priority) {
//        this.priority = priority;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//
//    public String getType() {
//        return type;
//    }
//
//    public void setType(String type) {
//        this.type = type;
//    }
//
//    public String getSprint() {
//        return sprint;
//    }
//
//    public void setSprint(String sprint) {
//        this.sprint = sprint;
//    }
//
//    public int getStoryPoint() {
//        return storyPoint;
//    }
//
//    public void setStoryPoint(int storyPoint) {
//        this.storyPoint = storyPoint;
//    }
//
//    public String getTags() {
//        return tags;
//    }
//
//    public void setTags(String tags) {
//        this.tags = tags;
//    }
//
//    public LocalDate getCreatedOn() {
//        return createdOn;
//    }
//
//    public void setCreatedOn(LocalDate createdOn) {
//        this.createdOn = createdOn;
//    }
//
//    public LocalDate getLastUpdated() {
//        return lastUpdated;
//    }
//
//    public void setLastUpdated(LocalDate lastUpdated) {
//        this.lastUpdated = lastUpdated;
//    }
}

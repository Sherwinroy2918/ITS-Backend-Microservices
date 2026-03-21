package com.deloitte.service;

import java.util.List;

import com.deloitte.dto.CreateIssueDto;
import com.deloitte.dto.UpdateIssueDto;
import com.deloitte.entity.Issue;

public interface IssueService {

    Issue createIssue(CreateIssueDto dto);
    
    Issue updateIssue(int issueId, UpdateIssueDto dto);

    Issue getIssueById(int issueId);

    List<Issue> getAllIssues();

    List<Issue> getIssuesByProjectId(int projectId);

    List<Issue> getIssuesByOwner(int ownerId);

    List<Issue> getIssuesByAssignee(int assigneeId);

}
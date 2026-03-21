package com.deloitte.service;

import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.dto.CreateIssueDto;
import com.deloitte.dto.UpdateIssueDto;
import com.deloitte.entity.Issue;
import com.deloitte.entity.IssueType;
import com.deloitte.entity.Priority;
import com.deloitte.entity.Status;
import com.deloitte.exception.IssueNotFoundException;
import com.deloitte.repository.IssueRepository;

@Service
public class IssueServiceImpl implements IssueService {

	private static final Logger log = LoggerFactory.getLogger(IssueServiceImpl.class);

	@Autowired
	IssueRepository issueRepository;

	@Override
	public Issue createIssue(CreateIssueDto dto) {

		log.info("Creating issue: projectId={}, assignee={}, createdBy={}", dto.getProjectId(), dto.getAssignee(), dto.getCreatedBy());

	    Issue issue = new Issue();

	    issue.setAssignee(dto.getAssignee());
	    issue.setCreatedBy(dto.getCreatedBy());
	    issue.setProjectId(dto.getProjectId());

	    issue.setSummary(dto.getSummary());
	    issue.setDescription(dto.getDescription());

	    issue.setPriority(Priority.valueOf(dto.getPriority()));
	    issue.setStatus(Status.valueOf(dto.getStatus()));
	    issue.setType(IssueType.valueOf(dto.getType()));

	    issue.setSprint(dto.getSprint());
	    issue.setStoryPoint(dto.getStoryPoint());
	    issue.setTags(dto.getTags());

	    issue.setCreatedOn(LocalDate.now());
	    issue.setLastUpdated(LocalDate.now());

	    Issue saved = issueRepository.save(issue);
	    log.info("Created issue: issueId={}, projectId={}", saved.getIssueId(), saved.getProjectId());
	    return saved;
	}

	@Override
	public Issue updateIssue(int issueId, UpdateIssueDto dto) {
		log.info("Updating issue: issueId={}", issueId);

		Issue existing = issueRepository.findById(issueId).orElseThrow(() -> {
			return new RuntimeException("Issue not found");
		});
		try {

		existing.setSummary(dto.getSummary());
		existing.setDescription(dto.getDescription());

		existing.setPriority(Priority.valueOf(dto.getPriority().trim().toUpperCase()));
		existing.setStatus(Status.valueOf(dto.getStatus().trim().toUpperCase()));
		existing.setType(IssueType.valueOf(dto.getType().trim().toUpperCase()));
		}catch (IllegalArgumentException e) {
			throw new RuntimeException("Invalid enum value provided");
		}

		existing.setSprint(dto.getSprint());
		existing.setStoryPoint(dto.getStoryPoint());
		existing.setTags(dto.getTags());
		existing.setAssignee(dto.getAssignee());

		existing.setLastUpdated(LocalDate.now());

		Issue saved = issueRepository.save(existing);
		log.info("Updated issue: issueId={}", saved.getIssueId());
		return saved;
	}

	@Override
	public Issue getIssueById(int id) {
		
		return issueRepository.findById(id).orElseThrow(() -> {
			log.warn("Issue not found by id: issueId={}", id);
			return new IssueNotFoundException("Issue not found with id " + id);
		});
	}

	@Override
	public List<Issue> getAllIssues() {
		log.debug("Fetching all issues");
		List<Issue> issues = issueRepository.findAll();
		log.info("Fetched all issues: count={}", issues.size());
		return issues;
	}

	@Override
	public List<Issue> getIssuesByProjectId(int projectId) {
		List<Issue> issues = issueRepository.findByProjectId(projectId);
		log.info("Fetched issues by project: projectId={}, count={}", projectId, issues.size());
		return issues;
	}

	@Override
	public List<Issue> getIssuesByOwner(int ownerId) {
		List<Issue> issues = issueRepository.findByCreatedBy(ownerId);
		log.info("Fetched issues by owner: ownerId={}, count={}", ownerId, issues.size());
		return issues;
	}

	@Override
	public List<Issue> getIssuesByAssignee(int assigneeId) {
		List<Issue> issues = issueRepository.findByAssignee(assigneeId);
		log.info("Fetched issues by assignee: assigneeId={}, count={}", assigneeId, issues.size());
		return issues;
	}

}


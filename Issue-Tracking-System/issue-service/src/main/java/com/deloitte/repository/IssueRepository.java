package com.deloitte.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Integer> {
	List<Issue> findByProjectId(int projectId);

	List<Issue> findByCreatedBy(int ownerId);  // the project owner id

	List<Issue> findByAssignee(int assigneeId);

}

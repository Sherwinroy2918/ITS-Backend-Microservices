package com.deloitte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.dto.CreateIssueDto;
import com.deloitte.dto.UpdateIssueDto;
import com.deloitte.entity.Issue;
import com.deloitte.service.IssueService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;


@RestController
// @CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("${endpoint.issue.root}")
public class IssueController {

    @Autowired
    private IssueService issueService;

    @Operation(summary="Create an Issue")
    @PostMapping
    public ResponseEntity<Issue> createIssue(@RequestBody CreateIssueDto dto) {
        Issue issue = issueService.createIssue(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(issue);
    }

    @Operation(summary="Update issue using IssueId")
    @PutMapping("${endpoint.issue.update}")
    public ResponseEntity<Issue> updateIssue(@PathVariable int id,@Valid @RequestBody UpdateIssueDto dto) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(issueService.updateIssue(id, dto));
    }

    @Operation(summary="Get Issues By IssueId")
    @GetMapping("${endpoint.issue.id}")
    public ResponseEntity<Issue> getIssue(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(issueService.getIssueById(id));
    }

    @Operation(summary="Get all Issues")
    @GetMapping
    public ResponseEntity<List<Issue>> getAllIssues() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(issueService.getAllIssues());
    }

    @Operation(summary="Get all Issues by ProjectId")
    @GetMapping("${endpoint.issue.projectId}")
    public ResponseEntity<List<Issue>> getIssuesByProject(@PathVariable int projectId) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(issueService.getIssuesByProjectId(projectId));
    }

    @Operation(summary="Get all Issues By OwnerId")
    @GetMapping("${endpoint.issue.creatorId}")
    public ResponseEntity<List<Issue>> getIssuesByOwner(@PathVariable("userId") int ownerId) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(issueService.getIssuesByOwner(ownerId));
    }

    @Operation(summary="Get all Issues By AssigneeId")
    @GetMapping("${endpoint.issue.assigneeId}")
    public ResponseEntity<List<Issue>> getIssuesByAssignee(@PathVariable int assigneeId) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(issueService.getIssuesByAssignee(assigneeId));
    }
}

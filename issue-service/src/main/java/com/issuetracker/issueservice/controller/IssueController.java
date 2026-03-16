package com.issuetracker.issueservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.issuetracker.issueservice.entity.Issue;
import com.issuetracker.issueservice.service.IssueService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("${endpoint.issue.root}")
public class IssueController {

    private static final Logger logger = LoggerFactory.getLogger(IssueController.class);

    @Autowired
    IssueService issueService;

    @PostMapping("${endpoint.issue.create}")
    public ResponseEntity<Issue> createIssue(@Valid @RequestBody Issue issue){

        logger.info("Received request to create issue for projectId: {}", issue.getProjectId());

        Issue created = issueService.createIssue(issue);

        logger.info("Issue created successfully with id: {}", created.getIssueId());

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("${endpoint.issue.getById}")
    public ResponseEntity<Issue> getIssue(@PathVariable Long issueId){

        logger.info("Received request to fetch issue with id: {}", issueId);

        Issue issue = issueService.getIssue(issueId);

        logger.info("Issue retrieved successfully with id: {}", issueId);

        return ResponseEntity.ok(issue);
    }

    @PutMapping("${endpoint.issue.update}")
    public ResponseEntity<Issue> updateIssue(@PathVariable Long issueId,
                                             @RequestBody Issue issue){

        logger.info("Received request to update issue with id: {}", issueId);

        Issue updated = issueService.updateIssue(issueId, issue);

        if(updated != null){
            logger.info("Issue updated successfully with id: {}", issueId);
            return ResponseEntity.ok(updated);
        }

        logger.warn("Issue not found for update with id: {}", issueId);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("${endpoint.issue.getAll}")
    public ResponseEntity<Page<Issue>> getAllIssues(
            @RequestParam(defaultValue = "0") int page){

        logger.info("Received request to fetch all issues with pagination. Page: {}", page);

        Page<Issue> issues = issueService.getAllIssues(page);

        logger.info("Total issues in this page: {}", issues.getNumberOfElements());

        return ResponseEntity.ok(issues);
    }

    @GetMapping("${endpoint.issue.project}")
    public ResponseEntity<List<Issue>> getIssuesByProject(@PathVariable Long projectId){

        logger.info("Received request to fetch issues for projectId: {}", projectId);

        List<Issue> issues = issueService.getIssuesByProject(projectId);

        logger.info("Total issues found for projectId {} : {}", projectId, issues.size());

        return ResponseEntity.ok(issues);
    }

    @GetMapping("${endpoint.issue.owner}")
    public ResponseEntity<List<Issue>> getIssuesByOwner(@PathVariable Long ownerId){

        logger.info("Received request to fetch issues created by ownerId: {}", ownerId);

        List<Issue> issues = issueService.getIssuesByOwner(ownerId);

        logger.info("Total issues found for ownerId {} : {}", ownerId, issues.size());

        return ResponseEntity.ok(issues);
    }

    @GetMapping("${endpoint.issue.assignee}")
    public ResponseEntity<List<Issue>> getIssuesByAssignee(@PathVariable Long assigneeId){

        logger.info("Received request to fetch issues assigned to assigneeId: {}", assigneeId);

        List<Issue> issues = issueService.getIssuesByAssignee(assigneeId);

        logger.info("Total issues found for assigneeId {} : {}", assigneeId, issues.size());

        return ResponseEntity.ok(issues);
    }
}
package com.issuetracker.issueservice.service;

import java.util.List;
import org.springframework.data.domain.Page;

import com.issuetracker.issueservice.entity.Issue;

public interface IssueService {

    Issue createIssue(Issue issue);

    Issue updateIssue(Long issueId, Issue issue);

    Issue getIssue(Long issueId);

    Page<Issue> getAllIssues(int page);

    List<Issue> getIssuesByProject(Long projectId);

    List<Issue> getIssuesByOwner(Long ownerId);

    List<Issue> getIssuesByAssignee(Long assigneeId);
}
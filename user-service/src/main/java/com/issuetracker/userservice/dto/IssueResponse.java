package com.issuetracker.userservice.dto;

import java.util.List;

public class IssueResponse {

    private String message;
    private List<Issue> issues;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<Issue> getIssues() {
        return issues;
    }

    public void setIssues(List<Issue> issues) {
        this.issues = issues;
    }
}

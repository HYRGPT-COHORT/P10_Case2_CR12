package com.issuetracker.issueservice.exception;

public class IssueNotFoundException extends GlobalException {

    public IssueNotFoundException(String message) {
        super(message);
    }
}
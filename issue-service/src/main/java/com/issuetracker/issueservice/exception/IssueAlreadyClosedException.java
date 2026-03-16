package com.issuetracker.issueservice.exception;

public class IssueAlreadyClosedException extends GlobalException {

    public IssueAlreadyClosedException(String message) {
        super(message);
    }
}
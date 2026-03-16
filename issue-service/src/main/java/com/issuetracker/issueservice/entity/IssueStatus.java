package com.issuetracker.issueservice.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.issuetracker.issueservice.exception.InvalidStatusException;

public enum IssueStatus {

    TO_DO,
    IN_PROGRESS,
    DONE;

    @JsonCreator
    public static IssueStatus fromString(String value) {

        if (value == null) {
            return null;
        }

        String formatted =
                value.toUpperCase()
                     .replace(" ", "_")
                     .replace("-", "_");

        try {
            return IssueStatus.valueOf(formatted);
        }
        catch (IllegalArgumentException e) {
            throw new InvalidStatusException(
                "Invalid Status! Allowed values: TO_DO, IN_PROGRESS, DONE"
            );
        }
    }
}

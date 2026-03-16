package com.issuetracker.issueservice.entity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.issuetracker.issueservice.exception.InvalidPriorityException;

public enum Priority {

    LOW,
    MEDIUM,
    HIGH;

    @JsonCreator
    public static Priority fromString(String value) {

        if (value == null) {
            return null;
        }

        try {
            return Priority.valueOf(value.toUpperCase());
        }
        catch (IllegalArgumentException e) {
            throw new InvalidPriorityException(
                "Invalid Priority! Allowed values: LOW, MEDIUM, HIGH"
            );
        }
    }
}

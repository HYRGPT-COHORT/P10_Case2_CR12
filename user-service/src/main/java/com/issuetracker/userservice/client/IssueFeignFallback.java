package com.issuetracker.userservice.client;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Component;

import com.issuetracker.userservice.dto.Issue;

@Component
public class IssueFeignFallback implements IssueFeignClient {

    @Override
    public List<Issue> getIssuesByAssignee(Long assigneeId) {

        System.out.println("Issue Service is DOWN. Returning empty issue list.");

        return Collections.emptyList();
    }
}
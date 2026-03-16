package com.issuetracker.userservice.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.issuetracker.userservice.dto.Issue;

@FeignClient(name="issue-service",
             path="/api/issues"
             

//             path="/api/issues", 
//             fallback = IssueFeignFallback.class
		
		)
public interface IssueFeignClient {

    @GetMapping("/assignee/{assigneeId}")
    List<Issue> getIssuesByAssignee(@PathVariable("assigneeId") Long assigneeId);

}




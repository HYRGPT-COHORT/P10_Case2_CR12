package com.issuetracker.projectservice.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.issuetracker.projectservice.dto.Issue;

@FeignClient(name="issue-service",path="/api/issues")
public interface IssueFeignClient {

 @GetMapping("/project/{projectId}")
 List<Issue> getIssuesByProject(@PathVariable Long projectId);

}
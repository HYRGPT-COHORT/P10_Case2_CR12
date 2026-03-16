package com.issuetracker.projectservice.service;

import java.util.List;

import com.issuetracker.projectservice.dto.Issue;
import com.issuetracker.projectservice.entity.Project;

public interface ProjectService {

 Project createProject(Project project);

 List<Project> getAllProjects();

 Project getProject(Long id);

 Project updateProject(Project project);

 void deleteProject(Long id);

 List<Issue> getProjectIssues(Long projectId);

 List<Issue> getProjectIssuesByName(String projectName);

 List<Project> getProjectsByOwner(Long ownerId);

}
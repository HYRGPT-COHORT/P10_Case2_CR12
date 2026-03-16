package com.issuetracker.projectservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.issuetracker.projectservice.entity.Project;
import com.issuetracker.projectservice.service.ProjectService;
import com.issuetracker.projectservice.dto.Issue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("${endpoint.project.root}")
public class ProjectController {

    private static final Logger logger = LoggerFactory.getLogger(ProjectController.class);

    @Autowired
    ProjectService projectService;

    @PostMapping
    public ResponseEntity<Project> createProject(@RequestBody Project project){

        logger.info("Request received to create project with name: {}", project.getProjectName());

        Project created = projectService.createProject(project);

        logger.info("Project created successfully with id: {}", created.getId());

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Project>> getProjects(){

        logger.info("Fetching all projects");

        List<Project> projects = projectService.getAllProjects();

        logger.info("Total projects fetched: {}", projects.size());

        return ResponseEntity.ok(projects);
    }

    @GetMapping("${endpoint.project.getById}")
    public ResponseEntity<Project> getProject(@PathVariable Long projectId){

        logger.info("Fetching project with id: {}", projectId);

        Project project = projectService.getProject(projectId);

        if(project != null){
            logger.info("Project found with id: {}", projectId);
            return ResponseEntity.ok(project);
        }

        logger.warn("Project not found with id: {}", projectId);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PutMapping("${endpoint.project.update}")
    public ResponseEntity<Project> updateProject(@PathVariable Long projectId,
                                                 @RequestBody Project project){

        logger.info("Request received to update project with id: {}", projectId);

        Project existing = projectService.getProject(projectId);

        if(existing == null){
            logger.warn("Project not found for update with id: {}", projectId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        project.setId(projectId);

        Project updated = projectService.updateProject(project);

        logger.info("Project updated successfully with id: {}", projectId);

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("${endpoint.project.delete}")
    public ResponseEntity<String> deleteProject(@PathVariable Long projectId){

        logger.info("Request received to delete project with id: {}", projectId);

        Project project = projectService.getProject(projectId);

        if(project == null){
            logger.warn("Project not found for deletion with id: {}", projectId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        projectService.deleteProject(projectId);

        logger.info("Project deleted successfully with id: {}", projectId);

        return ResponseEntity.ok("Project deleted");
    }

    @GetMapping("${endpoint.project.issues}")
    public ResponseEntity<List<Issue>> projectIssues(@PathVariable Long projectId){

        logger.info("Fetching issues for project id: {}", projectId);

        Project project = projectService.getProject(projectId);

        if(project == null){
            logger.warn("Project not found while fetching issues for id: {}", projectId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        List<Issue> issues = projectService.getProjectIssues(projectId);

        logger.info("Issues fetched successfully for project id: {}", projectId);

        return ResponseEntity.ok(issues);
    }

    @GetMapping("${endpoint.project.issuesByName}")
    public ResponseEntity<List<Issue>> projectIssuesByName(@PathVariable String projectName){

        logger.info("Fetching issues for project name: {}", projectName);

        List<Issue> issues = projectService.getProjectIssuesByName(projectName);

        if(issues != null){
            logger.info("Issues fetched successfully for project name: {}", projectName);
            return ResponseEntity.ok(issues);
        }

        logger.warn("Project not found with name: {}", projectName);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("${endpoint.project.byOwner}")
    public ResponseEntity<List<Project>> projectsByOwner(@PathVariable Long ownerId){

        logger.info("Fetching projects for owner id: {}", ownerId);

        List<Project> projects = projectService.getProjectsByOwner(ownerId);

        if(projects.isEmpty()){
            logger.warn("No projects found for owner id: {}", ownerId);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        logger.info("Projects fetched successfully for owner id: {}", ownerId);

        return ResponseEntity.ok(projects);
    }
}

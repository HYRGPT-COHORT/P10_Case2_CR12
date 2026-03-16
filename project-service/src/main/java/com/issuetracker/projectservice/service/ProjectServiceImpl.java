package com.issuetracker.projectservice.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.issuetracker.projectservice.client.IssueFeignClient;
import com.issuetracker.projectservice.dto.Issue;
import com.issuetracker.projectservice.entity.Project;
import com.issuetracker.projectservice.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService{

    @Autowired
    ProjectRepository projectRepository;

    @Autowired
    IssueFeignClient issueFeignClient;

    @Override
    public Project createProject(Project project) {

        
        if(project.getStartDate() == null){
            project.setStartDate(LocalDate.now());
        }

        return projectRepository.save(project);
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public Project getProject(Long id) {
        return projectRepository.findById(id).orElse(null);
    }

    @Override
    public Project updateProject(Project project) {

        Project existing = projectRepository.findById(project.getId()).orElse(null);

        if(existing == null){
            return null;
        }

       
        if(project.getProjectName() != null){
            existing.setProjectName(project.getProjectName());
        }

        if(project.getProjectOwner() != null){
            existing.setProjectOwner(project.getProjectOwner());
        }

        if(project.getStartDate() != null){
            existing.setStartDate(project.getStartDate());
        }

        if(project.getEndDate() != null){
            existing.setEndDate(project.getEndDate());
        }

        return projectRepository.save(existing);
    }

    @Override
    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

    @Override
    public List<Issue> getProjectIssues(Long projectId) {
        return issueFeignClient.getIssuesByProject(projectId);
    }

    @Override
    public List<Issue> getProjectIssuesByName(String projectName) {

        Project project = projectRepository.findByProjectName(projectName);

        if(project == null)
            return null;

        return issueFeignClient.getIssuesByProject(project.getId());
    }

    @Override
    public List<Project> getProjectsByOwner(Long ownerId) {
        return projectRepository.findByProjectOwner(ownerId);
    }
}

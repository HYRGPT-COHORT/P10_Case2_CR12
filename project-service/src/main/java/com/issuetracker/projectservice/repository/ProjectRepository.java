package com.issuetracker.projectservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.issuetracker.projectservice.entity.Project;

public interface ProjectRepository extends JpaRepository<Project,Long>{

 List<Project> findByProjectOwner(Long ownerId);

 Project findByProjectName(String projectName);

}
package com.issuetracker.issueservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.issuetracker.issueservice.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue,Long>{

    Page<Issue> findAll(Pageable pageable);

    List<Issue> findByProjectId(Long projectId);

    List<Issue> findByCreatedBy(Long ownerId);

    List<Issue> findByAssignee(Long assigneeId);

}

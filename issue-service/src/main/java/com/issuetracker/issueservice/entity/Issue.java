package com.issuetracker.issueservice.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

import jakarta.validation.constraints.*;


@Entity
@Table(name="tbl_issues")
public class Issue {

    @Id
    @TableGenerator(name="issue_gen", initialValue=1000, allocationSize=1)
    @GeneratedValue(strategy=GenerationType.TABLE, generator="issue_gen")
    
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Column(name="issue_id")
    private Long issueId;

    @NotNull(message = "Assignee is required")
    @Column(name="assignee_id", nullable=false)
    private Long assignee;


    @NotNull(message = "CreatedBy is required")
    @Column(name="created_by", nullable=false)
    private Long createdBy;

    
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)    
    @Column(name="created_on")
    private LocalDate createdOn;

    @NotBlank(message = "Description cannot be empty")
    private String description;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)    
    @Column(name="last_updated_on")
    private LocalDate lastUpdatedOn;

    @NotNull(message = "Priority is required")
    @Enumerated(EnumType.STRING)
    @Schema(allowableValues = {"HIGH","MEDIUM","LOW"})
    private Priority priority;
    

    @NotNull(message = "ProjectId is required")
    @Column(name="project_id", nullable=false)
    private Long projectId;

    @NotBlank(message = "Sprint cannot be empty")
    private String sprint;

    @NotNull(message = "Status is required")
    @Enumerated(EnumType.STRING)
    @Schema(allowableValues = {"TO_DO","IN_PROGRESS","DONE"})
    private IssueStatus status;

    @NotNull(message = "StoryPoints required")
    @Column(name="story_points")
    private Integer storyPoints;

    @NotBlank(message = "Summary cannot be empty")
    private String summary;

    @NotBlank(message = "Tags cannot be empty")
    private String tags;

    @NotBlank(message = "Type cannot be empty")
    private String type;

    public Long getIssueId() {
        return issueId;
    }

    public void setIssueId(Long issueId) {
        this.issueId = issueId;
    }

    public Long getAssignee() {
        return assignee;
    }

    public void setAssignee(Long assignee) {
        this.assignee = assignee;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDate getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDate createdOn) {
        this.createdOn = createdOn;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getLastUpdatedOn() {
        return lastUpdatedOn;
    }

    public void setLastUpdatedOn(LocalDate lastUpdatedOn) {
        this.lastUpdatedOn = lastUpdatedOn;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getSprint() {
        return sprint;
    }

    public void setSprint(String sprint) {
        this.sprint = sprint;
    }

    public IssueStatus getStatus() {
        return status;
    }

    public void setStatus(IssueStatus status) {
        this.status = status;
    }

    public Integer getStoryPoints() {
        return storyPoints;
    }

    public void setStoryPoints(Integer storyPoints) {
        this.storyPoints = storyPoints;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}


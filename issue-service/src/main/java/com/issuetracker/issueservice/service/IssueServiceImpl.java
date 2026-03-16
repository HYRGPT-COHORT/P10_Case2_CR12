package com.issuetracker.issueservice.service;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.issuetracker.issueservice.entity.Issue;
import com.issuetracker.issueservice.entity.IssueStatus;
import com.issuetracker.issueservice.repository.IssueRepository;

import com.issuetracker.issueservice.exception.IssueAlreadyClosedException;
import com.issuetracker.issueservice.exception.IssueNotFoundException;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
public class IssueServiceImpl implements IssueService {

	@Autowired
	IssueRepository issueRepository;

	@Override
	public Issue createIssue(Issue issue) {
		if (issue.getCreatedOn() == null) {
			issue.setCreatedOn(LocalDate.now());
		}
		issue.setLastUpdatedOn(LocalDate.now());
		return issueRepository.save(issue);
	}

	@Override
	public Issue updateIssue(Long issueId, Issue issue) {

		Issue existing = issueRepository.findById(issueId)
				.orElseThrow(() -> new IssueNotFoundException("Issue not found with id : " + issueId));

		// prevent updating closed issues
		if (existing.getStatus() == IssueStatus.DONE) {
			throw new IssueAlreadyClosedException("Issue is already closed and cannot be updated");
		}

		BeanUtils.copyProperties(issue, existing, getNullPropertyNames(issue));

		existing.setLastUpdatedOn(LocalDate.now());

		return issueRepository.save(existing);
	}

	// HELPER METHOD
	private String[] getNullPropertyNames(Object source) {
		final BeanWrapper src = new BeanWrapperImpl(source);
		java.beans.PropertyDescriptor[] pds = src.getPropertyDescriptors();

		Set<String> emptyNames = new HashSet<>();
		for (java.beans.PropertyDescriptor pd : pds) {
			Object srcValue = src.getPropertyValue(pd.getName());
			
			if (srcValue == null) {
				emptyNames.add(pd.getName());
			}
		}

		
		emptyNames.add("issueId");

		String[] result = new String[emptyNames.size()];
		return emptyNames.toArray(result);
	}

	@Override
	public Issue getIssue(Long issueId) {
		return issueRepository.findById(issueId)
				.orElseThrow(() -> new IssueNotFoundException("Issue not found with id : " + issueId));
	}

//	@Override
//	public List<Issue> getAllIssues() {
//		return issueRepository.findAll();
//	}

	@Override
	public List<Issue> getIssuesByProject(Long projectId) {
		return issueRepository.findByProjectId(projectId);
	}

	@Override
	public List<Issue> getIssuesByOwner(Long ownerId) {
		return issueRepository.findByCreatedBy(ownerId);
	}

	@Override
	public List<Issue> getIssuesByAssignee(Long assigneeId) {
		return issueRepository.findByAssignee(assigneeId);
	}
	
	
	@Override
	public Page<Issue> getAllIssues(int page) {

	    Pageable pageable = PageRequest.of(page, 2);

	    return issueRepository.findAll(pageable);
	}
}
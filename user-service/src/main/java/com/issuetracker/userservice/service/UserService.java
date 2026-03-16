package com.issuetracker.userservice.service;

import java.util.List;

import com.issuetracker.userservice.dto.Issue;
import com.issuetracker.userservice.entity.User;

public interface UserService {

    User signup(User user);

    User login(String email,String password);

    List<User> getAllUsers();

    User getUser(Long id);

    List<Issue> getUserIssues(Long id);

    List<Issue> getUserIssuesByUsername(String username);

}
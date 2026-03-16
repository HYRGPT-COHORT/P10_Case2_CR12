package com.issuetracker.userservice.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.issuetracker.userservice.entity.User;
import com.issuetracker.userservice.service.UserService;
import com.issuetracker.userservice.dto.Issue;
import com.issuetracker.userservice.dto.IssueResponse;
import com.issuetracker.userservice.dto.LoginRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("${endpoint.user.root}")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    UserService userService;

    @PostMapping("${endpoint.user.signup}")
    public ResponseEntity<Map<String, Object>> signup(@RequestBody User user) {

        logger.info("Signup request received for email: {}", user.getEmail());

        User saved = userService.signup(user);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Signup successful");
        response.put("user", saved);

        logger.info("Signup successful for userId: {}", saved.getUserId());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("${endpoint.user.login}")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest request) {

        logger.info("Login request received for email: {}", request.getEmail());

        User login = userService.login(request.getEmail(), request.getPassword());

        if (login != null) {

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Login successful");
            response.put("user", login);

            logger.info("Login successful for userId: {}", login.getUserId());

            return ResponseEntity.ok(response);
        }

        logger.warn("Login failed for email: {}", request.getEmail());

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @GetMapping
    public ResponseEntity<List<User>> getUsers() {

        logger.info("Fetching all users");

        List<User> users = userService.getAllUsers();

        logger.info("Total users fetched: {}", users.size());

        return ResponseEntity.ok(users);
    }

    @GetMapping("${endpoint.user.getById}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {

        logger.info("Fetching user with id: {}", id);

        User user = userService.getUser(id);

        if (user != null) {
            logger.info("User found with id: {}", id);
            return ResponseEntity.ok(user);
        }

        logger.warn("User not found with id: {}", id);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("${endpoint.user.getIssues}")
    public ResponseEntity<IssueResponse> getUserIssues(@PathVariable Long id){

        logger.info("Fetching issues for user id: {}", id);

        User user = userService.getUser(id);

        if(user == null){
            logger.warn("User not found for id: {}", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        IssueResponse response = new IssueResponse();

        List<Issue> issues = userService.getUserIssues(id);

        if(issues == null){

            logger.error("Issue service unavailable while fetching issues for user id: {}", id);

            response.setIssues(Collections.emptyList());
            response.setMessage("Issue service is currently unavailable");

            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(response);
        }

        logger.info("Issues fetched successfully for user id: {}", id);

        response.setIssues(issues);
        response.setMessage("Issues fetched successfully");

        return ResponseEntity.ok(response);
    }

    @GetMapping("${endpoint.user.getIssuesByUsername}")
    public ResponseEntity<List<Issue>> getIssuesByUsername(@PathVariable String username){

        logger.info("Fetching issues for username: {}", username);

        List<Issue> issues = userService.getUserIssuesByUsername(username);

        if(issues != null){
            logger.info("Issues fetched successfully for username: {}", username);
            return ResponseEntity.ok(issues);
        }

        logger.warn("User not found for username: {}", username);

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}


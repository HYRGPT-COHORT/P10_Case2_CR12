package com.issuetracker.userservice.service;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.issuetracker.userservice.client.IssueFeignClient;
import com.issuetracker.userservice.dto.Issue;
import com.issuetracker.userservice.entity.User;
import com.issuetracker.userservice.repository.UserRepository;
import com.issuetracker.userservice.exception.EmailAlreadyExistsException;

@Service
public class UserServiceImpl implements UserService{

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    UserRepository userRepository;

    @Autowired
    IssueFeignClient issueFeignClient;

    @Override
    public User signup(User user) {

        User existing=userRepository.findByEmail(user.getEmail());

        if(existing!=null){
            logger.warn("Signup failed: Email already exists {}", user.getEmail());
            throw new EmailAlreadyExistsException("Email already registered");
        }

        logger.info("Signup successful for email {}", user.getEmail());

        return userRepository.save(user);
    }

    @Override
    public User login(String email,String password) {

        logger.info("Login attempt for email {}", email);

        return userRepository.findByEmailAndPassword(email,password);
    }

    @Override
    public List<User> getAllUsers() {

        logger.info("Fetching all users");

        return userRepository.findAll();
    }

    @Override
    public User getUser(Long id) {

        logger.info("Fetching user with id {}", id);

        return userRepository.findById(id).orElse(null);
    }
    
    
    
    
    
    
//	@Override
//	public List<Issue> getUserIssues(Long id) {
//		return issueFeignClient.getIssuesByAssignee(id);
//	}
//
//	@Override
//	public List<Issue> getUserIssuesByUsername(String username) {
//
//		User user = userRepository.findByName(username);
//
//		if (user == null)
//			return null;
//
//		return issueFeignClient.getIssuesByAssignee(user.getUserId());
//	}
    
    
    
    
    

    @Override
    public List<Issue> getUserIssues(Long id) {

        try {

            logger.info("Fetching issues for user id {}", id);

            return issueFeignClient.getIssuesByAssignee(id);

        } catch (Exception e) {

            logger.error("Issue Service unavailable while fetching issues for user id {}", id, e);

            return null;
        }
    }

    @Override
    public List<Issue> getUserIssuesByUsername(String username) {

        User user=userRepository.findByName(username);

        if(user==null){
            logger.warn("Username {} not found while fetching issues", username);
            return null;
        }

        try {

            logger.info("Fetching issues for username {}", username);

            return issueFeignClient.getIssuesByAssignee(user.getUserId());

        } catch (Exception e) {

            logger.error("Issue Service unavailable while fetching issues for username {}", username, e);

            return Collections.emptyList();
        }
    }
}
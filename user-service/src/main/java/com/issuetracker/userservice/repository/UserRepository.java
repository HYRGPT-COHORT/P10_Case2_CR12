package com.issuetracker.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.issuetracker.userservice.entity.User;

public interface UserRepository extends JpaRepository<User,Long>{

    User findByEmailAndPassword(String email,String password);

    User findByName(String name);

    User findByEmail(String email);

}
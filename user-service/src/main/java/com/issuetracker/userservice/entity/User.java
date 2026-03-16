package com.issuetracker.userservice.entity;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name="tbl_users")
public class User {

    @Id
    @TableGenerator(name="user_gen",initialValue=1000,allocationSize=1)
    @GeneratedValue(strategy=GenerationType.TABLE,generator="user_gen")
    
    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long userId;

    private String name;
    private String email;
    private String password;
    private String profileImage;

    private byte role;

    public Long getUserId() { return userId; }

    public void setUserId(Long userId) { this.userId = userId; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }

    public void setPassword(String password) { this.password = password; }

    public String getProfileImage() { return profileImage; }

    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

    public byte getRole() { return role; }

    public void setRole(byte role) { this.role = role; }
}
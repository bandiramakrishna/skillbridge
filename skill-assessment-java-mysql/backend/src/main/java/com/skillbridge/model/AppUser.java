package com.skillbridge.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class AppUser {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String fullName;
    @Column(nullable = false, unique = true) private String email;
    @Column(nullable = false) private String passwordHash;
    @Column(nullable = false) private String branch;
    @Column(unique = true) private String authToken;

    public Long getId(){return id;}
    public String getFullName(){return fullName;}
    public void setFullName(String v){fullName=v;}
    public String getEmail(){return email;}
    public void setEmail(String v){email=v;}
    public String getPasswordHash(){return passwordHash;}
    public void setPasswordHash(String v){passwordHash=v;}
    public String getBranch(){return branch;}
    public void setBranch(String v){branch=v;}
    public String getAuthToken(){return authToken;}
    public void setAuthToken(String v){authToken=v;}
}

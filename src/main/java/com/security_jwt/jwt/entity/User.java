package com.security_jwt.jwt.entity;

import jakarta.persistence.*;

import java.util.Set;

@Entity
public class User {
    @Id
    private String userName;
    private String firstrName;
    private String lastName;
    private String userPassword;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name="USER_ROLE", joinColumns = {@JoinColumn(name="USER_ID")},inverseJoinColumns = {@JoinColumn(name="ROLE_ID")})
    private Set<Role> roles;

    public User() {
    }

    public User(String userName, String firstrName, String lastName, String userPassword, Set<Role> roles) {
        this.userName = userName;
        this.firstrName = firstrName;
        this.lastName = lastName;
        this.userPassword = userPassword;
        this.roles = roles;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getFirstrName() {
        return firstrName;
    }

    public void setFirstrName(String firstrName) {
        this.firstrName = firstrName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}

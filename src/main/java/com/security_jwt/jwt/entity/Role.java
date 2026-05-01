package com.security_jwt.jwt.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Role {
    @Id
    private String role;
    private String roleDescription;
    public Role(String roleDescription, String role) {
        this.roleDescription = roleDescription;
        this.role = role;
    }

    public Role() {
    }

    public String getRoleDescription() {
        return roleDescription;
    }

    public void setRoleDescription(String roleDescription) {
        this.roleDescription = roleDescription;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}

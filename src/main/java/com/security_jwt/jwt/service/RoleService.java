package com.security_jwt.jwt.service;

import com.security_jwt.jwt.entity.Role;
import com.security_jwt.jwt.repo.RoleRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RoleService {
    @Autowired
    private RoleRepo roleRepo;
    public Role createNewRole(Role role) {

        return roleRepo.save(role);
    }
}

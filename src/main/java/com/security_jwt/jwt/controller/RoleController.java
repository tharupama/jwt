package com.security_jwt.jwt.controller;

import com.security_jwt.jwt.entity.Role;
import com.security_jwt.jwt.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/role")
public class RoleController {
    @Autowired
    private RoleService roleService;
    @PostMapping("/create")
    public Role createNewRole(@RequestBody Role role){
        return roleService.createNewRole(role);
    }
}

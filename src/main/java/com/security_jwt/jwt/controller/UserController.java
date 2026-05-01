package com.security_jwt.jwt.controller;

import com.security_jwt.jwt.dto.SignupRequest;
import com.security_jwt.jwt.entity.User;
import com.security_jwt.jwt.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register-new-user")
    public User registerNewUser(@RequestBody SignupRequest signupRequest){
        return userService.registerNewUser(signupRequest);
    }

    @PostMapping("/init")
    public void initRoleAndUser(){
        userService.initRoleAndUser();
    }

    @PreAuthorize("hasRole('Admin')")
    @GetMapping("/for-admin")
    public String forAdmin(){
        return "only for admin";
    }

    @PreAuthorize("hasAnyRole('User','Admin')")
    @GetMapping("/for-user")
    public String forUser(){
        return "only for user";
    }
}

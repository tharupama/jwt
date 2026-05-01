package com.security_jwt.jwt.controller;

import com.security_jwt.jwt.service.JwtService;
import com.security_jwt.jwt.dto.LoginRequest;
import com.security_jwt.jwt.dto.LoginResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    @Autowired
    private JwtService jwtService;

    @PostMapping({"/authenticate"})

    public LoginResponse createTokenAndLogin(@RequestBody LoginRequest loginRequest )throws Exception{
        System.out.println(loginRequest);
        return jwtService.createJwtToken(loginRequest);
    }
}

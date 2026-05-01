package com.security_jwt.jwt.service;

import com.security_jwt.jwt.dto.SignupRequest;
import com.security_jwt.jwt.entity.Role;
import com.security_jwt.jwt.entity.User;
import com.security_jwt.jwt.repo.RoleRepo;
import com.security_jwt.jwt.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RoleRepo roleRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User registerNewUser(SignupRequest signupRequest) {
        if(!userRepo.existsById(signupRequest.getUsername())){
            User user = new User();
            user.setUserName(signupRequest.getUsername());
            user.setFirstrName(signupRequest.getUserFirstName());
            user.setLastName(signupRequest.getUserLastName());
            user.setUserPassword(getEncorderPassword(signupRequest.getUserPassword()));
            Set<Role> userRoles=new HashSet<>();

            if(signupRequest.getUserRole().equals("user")){

                    Role userRole = new Role();
                    userRole.setRole(signupRequest.getUserRole());
                    userRoles.add(userRole);

            }else{
                throw new RuntimeException("Invalid user role");
            }


            user.setRoles(userRoles);
            return userRepo.save(user);

        }else{
            throw new RuntimeException("User already exists");

        }

    }

    public void initRoleAndUser(){
        try {
            Role adminRole = new Role("admin role","Admin");
            if(!roleRepo.existsById("Admin")){
                roleRepo.save(adminRole);
            }
            Role userRole = new Role("user role","User");
            if(!roleRepo.existsById("User")){
                roleRepo.save(userRole);
            }

            if(!userRepo.existsById("Admin123")){
                    User user = new User();
                    user.setUserName("Admin123");
                    user.setFirstrName("admin");
                    user.setLastName("123");
                    user.setUserPassword(getEncorderPassword("admin123"));
                    Set<Role> adminRoles=new HashSet<>();
                    adminRoles.add(adminRole);

                    user.setRoles(adminRoles);
                    userRepo.save(user);
            }

            if(!userRepo.existsById("User123")){
                User user = new User();
                user.setUserName("User123");
                user.setFirstrName("user");
                user.setLastName("123");
                user.setUserPassword(getEncorderPassword("user123"));
                Set<Role> userRoles=new HashSet<>();
                userRoles.add(userRole);

                user.setRoles(userRoles);
                userRepo.save(user);
            }
        } catch (Exception e) {
            // Log the exception but don't fail startup
            System.err.println("Error initializing roles and users: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public String getEncorderPassword(String password){
        return passwordEncoder.encode(password);
    }
}

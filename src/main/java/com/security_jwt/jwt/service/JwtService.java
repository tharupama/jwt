package com.security_jwt.jwt.service;

import com.security_jwt.jwt.entity.User;
import com.security_jwt.jwt.repo.UserRepo;
import com.security_jwt.jwt.dto.LoginRequest;
import com.security_jwt.jwt.dto.LoginResponse;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.security_jwt.jwt.util.JwtUtil;

import java.util.HashSet;
import java.util.Set;

@Service
public class JwtService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    // Use ObjectProvider for lazy injection to break circular dependency
    @Autowired
    private ObjectProvider<AuthenticationManager> authenticationManagerProvider;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findById(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return new org.springframework.security.core.userdetails.User(
                user.getUserName(),
                user.getUserPassword(),
                getAuthority(user)
        );
    }
    //@Transactional
    public Set<SimpleGrantedAuthority> getAuthority(User user){
        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
        if (user.getRoles() != null) {
            user.getRoles().forEach(role -> {
                authorities.add(new SimpleGrantedAuthority("ROLE_"+role.getRole()));
            });
        }
        return authorities;
    }

    public LoginResponse createJwtToken(LoginRequest loginRequest) throws Exception {
        String userName = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        authenticate(userName, password);

        User user = userRepo.findById(userName)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + userName));

        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                user.getUserName(),
                user.getUserPassword(),
                getAuthority(user)
        );

        String newGeneratedToken = jwtUtil.generateToken(userDetails);
        return new LoginResponse(newGeneratedToken, user);
    }


    private void authenticate(String userName, String password) throws Exception{
        try {
            authenticationManagerProvider.getObject().authenticate(new UsernamePasswordAuthenticationToken(userName,password));
        }catch (BadCredentialsException e){
            throw new BadCredentialsException("Bad credentials");
        }
    }
}
